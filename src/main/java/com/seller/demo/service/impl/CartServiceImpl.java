package com.seller.demo.service.impl;
/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:27
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:27
 * @Description: 购物车接口实现
 */

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Cart;
import com.seller.demo.mapper.CartMapper;
import com.seller.demo.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Override
    public BaseResponse<Void> addCart(Integer userId, Integer productId, Integer count) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId)
                .eq(Cart::getProductId, productId);
        Cart cart = cartMapper.selectOne(wrapper);
        if(cart != null){
            cart.setCount(cart.getCount() + count);
            cartMapper.updateById(cart);
        }else{
            Cart newCart = new Cart();
            newCart.setUserId(userId);
            newCart.setProductId(productId);
            newCart.setCount(count);
            cartMapper.insert(newCart);
        }
        return BaseResponse.ok();
    }

    @Override
    public BaseResponse<List<Cart>> getCartList(Integer userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        return BaseResponse.ok(cartMapper.selectList(wrapper));
    }

    @Override
    public BaseResponse<Void> updateCart(Integer cartId, Integer count) {
        Cart cart = new Cart();
        cart.setId(cartId);
        cart.setCount(count);
        cartMapper.updateById(cart);
        return BaseResponse.ok();
    }

    @Override
    public BaseResponse<Void> deleteCart(Integer cartId) {
        cartMapper.deleteById(cartId);
        return BaseResponse.ok();
    }
}
