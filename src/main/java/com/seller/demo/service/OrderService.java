package com.seller.demo.service;

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Order;
import com.seller.demo.vo.OrderDetailVO;

import java.util.List;
import java.util.Map;

public interface OrderService {
    BaseResponse<Map<String,Object>> createOrder(Integer userId, List<Integer> cartIds);
    BaseResponse<OrderDetailVO> getOrderDetail(String orderId);
    BaseResponse<Void> payOrder(String orderId);
    BaseResponse<List<Order>> getOrderList(Integer userId,Integer pageIndex,Integer pageSize);
}
