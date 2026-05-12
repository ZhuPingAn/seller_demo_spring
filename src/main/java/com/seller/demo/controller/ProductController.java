package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:17
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:17
 * @Description: 商品接口
 */

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.seller.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 首页展示商品
     * @return 商品列表
     */
    @GetMapping("/recommend")
    public BaseResponse<List<Product>> productRecommend() {
        return productService.getRecommendProduct();
    }

    /**
     * 按分类获取商品
     * @param categoryId 分类ID
     * @return 该分类下商品
     */
    @GetMapping("/list")
    public BaseResponse<List<Product>> productList(@RequestParam("categoryId") Integer categoryId) {
        return productService.getProductByCategory(categoryId);
    }

    /**
     * 商品详情
     * @param productId 商品 ID
     * @return 商品详情 + 图片 + 介绍
     */
    @GetMapping("/detail")
    public BaseResponse<Product> productDetail(@RequestParam("productId") Integer productId) {
        return productService.getProductDetail(productId);
    }
}
