package com.seller.demo.service.impl;
/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:29
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:29
 * @Description: 商品接口实现
 */

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Product;
import com.seller.demo.mapper.ProductMapper;
import com.seller.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;


    @Override
    public BaseResponse<List<Product>> getProductByCategory(Integer categoryId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getCategoryId, categoryId);
        return BaseResponse.ok(productMapper.selectList(wrapper));
    }

    @Override
    public BaseResponse<Product> getProductDetail(Integer id) {
        return BaseResponse.ok(productMapper.selectById(id));
    }

    @Override
    public BaseResponse<List<Product>> getRecommendProduct() {
        return BaseResponse.ok(productMapper.selectList(null));
    }
}
