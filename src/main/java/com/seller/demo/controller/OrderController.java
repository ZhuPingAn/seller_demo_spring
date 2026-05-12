package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:28
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:28
 * @Description: 订单接口
 */


import org.springframework.web.bind.annotation.*;
import com.seller.demo.entity.BaseResponse;
import com.seller.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建订单（提交购物车）
     *
     * @param param 购物车实体，需要用到cartId
     * @return 订单号、订单信息
     */
    @PostMapping("/create")
    public BaseResponse orderCreate(@RequestBody Map<String, Object> param) {
        Integer userId = Integer.valueOf(param.get("userId").toString());
        List<Integer> cartIds = (List<Integer>) param.get("cartIds");
        return orderService.createOrder(userId, cartIds);
    }


    /**
     * 订单列表
     *
     * @param pageIndex 当前页码
     * @param pageSize  每页条数
     * @return 全部订单
     */
    @GetMapping("/list")
    public BaseResponse orderList(
            @RequestParam("userId") Integer userId,
            @RequestParam("pageIndex") Integer pageIndex,
            @RequestParam("pageIndex") Integer pageSize) {
        return orderService.getOrderList(userId,pageIndex,pageSize);
    }

    /**
     * 订单详情
     *
     * @param orderId 订单ID
     * @return 订单 + 商品明细
     */
    @GetMapping("/detail")
    public BaseResponse orderDetail(@RequestParam String orderId) {
        return orderService.getOrderDetail(orderId);
    }

    /**
     * 模拟订单支付
     *
     * @param param
     * @return
     */
    @PostMapping("/pay")
    public BaseResponse<Void> orderPay(@RequestBody Map<String, String> param) {
        String orderId = param.get("orderId");
        return orderService.payOrder(orderId);
    }
}
