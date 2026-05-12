package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:23
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:23
 * @Description: 购物车接口
 */

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * 加入购物车
     *
     * @param param 购物车实体，需要用到productId，count
     * @return 返回操作结果
     */
    @PostMapping("/add")
    public BaseResponse cartAdd(@RequestBody Map<String, Integer> param) {
        Integer userId = param.get("userId");
        Integer productId = param.get("productId");
        Integer count = param.get("count");
        return cartService.addCart(userId, productId, count);
    }

    /**
     * 购物车列表
     *
     * @return 购物车所有商品
     */
    @GetMapping("/list")
    public BaseResponse cartList(@RequestParam Integer userId) {
        return cartService.getCartList(userId);
    }

    /**
     * 更新购物车商品数量
     *
     * @param param 购物车实体，需要用到cartId，count
     * @return 操作结果
     */
    @PostMapping("/update")
    public BaseResponse cartUpdate(@RequestBody Map<String, Integer> param) {
        Integer cartId = param.get("cartId");
        Integer count = param.get("count");
        return cartService.updateCart(cartId, count);
    }

    /**
     * 删除购物车商品
     *
     * @param cartId 购物车ID
     * @return 操作结果
     */
    @PostMapping("/delete")
    public BaseResponse cartDelete(@RequestParam Integer cartId) {
        return cartService.deleteCart(cartId);
    }
}
