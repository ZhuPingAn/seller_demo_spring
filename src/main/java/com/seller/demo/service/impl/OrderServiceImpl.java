package com.seller.demo.service.impl;
/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:28
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:28
 * @Description: 订单接口实现
 */

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seller.demo.entity.*;
import com.seller.demo.mapper.CartMapper;
import com.seller.demo.mapper.OrderItemMapper;
import com.seller.demo.mapper.OrderMapper;
import com.seller.demo.mapper.ProductMapper;
import com.seller.demo.service.OrderService;
import com.seller.demo.vo.OrderDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private ProductMapper productMapper;

    @Override
    public BaseResponse<Map<String, Object>> createOrder(Integer userId, List<Integer> cartIds) {
        List<Cart> cartList = cartMapper.selectBatchIds(cartIds);
        if (cartList.isEmpty()) {
            return BaseResponse.fail("购物车无商品");
        }
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Cart cart : cartList) {
            Product product = productMapper.selectById(cart.getProductId());
            totalPrice = totalPrice.add(product.getPrice().multiply(new BigDecimal(cart.getCount())));
        }
        String orderId = System.currentTimeMillis() + "";
        Order order = new Order();
        order.setId(orderId);
        order.setUserId(userId);
        order.setTotalPrice(totalPrice);
        order.setStatus(0);
        order.setCreateTime(new Date());
        orderMapper.insert(order);

        for (Cart cart : cartList) {
            Product product = productMapper.selectById(cart.getProductId());
            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setProductImg(product.getImg());
            item.setPrice(product.getPrice());
            item.setCount(cart.getCount());
            orderItemMapper.insert(item);
        }
        cartMapper.deleteBatchIds(cartIds);
        Map<String, Object> res = new HashMap<>();
        res.put("orderId", orderId);
        res.put("totalPrice", totalPrice);
        return BaseResponse.ok(res);
    }

    @Override
    public BaseResponse<OrderDetailVO> getOrderDetail(String orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return BaseResponse.fail("订单不存在");
        }
        OrderDetailVO vo = new OrderDetailVO();
        vo.setId(order.getId());
        vo.setTotalPrice(order.getTotalPrice());
        vo.setStatus(order.getStatus());
        vo.setCreateTime(order.getCreateTime());
        vo.setPayTime(order.getPayTime());

        String statusText = switch (order.getStatus()) {
            case 0 -> "待支付";
            case 1 -> "已支付";
            case 2 -> "已发货";
            case 3 -> "已完成";
            default -> "未知状态";
        };
        vo.setStatusText(statusText);

        LambdaQueryWrapper<OrderItem> itemWrapper = new LambdaQueryWrapper<>();
        itemWrapper.eq(OrderItem::getOrderId, orderId);
        List<OrderItem> itemList = orderItemMapper.selectList(itemWrapper);
        vo.setItems(itemList);
        return BaseResponse.ok(vo);
    }

    @Override
    public BaseResponse<Void> payOrder(String orderId) {
        Order order = orderMapper.selectById(orderId);
        order.setStatus(1);
        order.setPayTime(new Date());
        orderMapper.updateById(order);
        return BaseResponse.ok();
    }

    @Override
    public BaseResponse<List<Order>> getOrderList(Integer userId,Integer pageIndex,Integer pageSize) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId);
        wrapper.orderByDesc(Order::getCreateTime);
        return BaseResponse.ok(orderMapper.selectList(wrapper));
    }
}
