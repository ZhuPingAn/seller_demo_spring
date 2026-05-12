package com.seller.demo.service;

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Cart;

import java.util.List;

public interface CartService {
    BaseResponse<Void> addCart(Integer userId, Integer productId, Integer count);
    BaseResponse<List<Cart>> getCartList(Integer userId);
    BaseResponse<Void> updateCart(Integer cartId, Integer count);
    BaseResponse<Void> deleteCart(Integer cartId);
}
