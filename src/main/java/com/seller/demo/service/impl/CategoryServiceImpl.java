package com.seller.demo.service.impl;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:57
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:57
 * @Description: 分类接口实现
 */

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Category;
import com.seller.demo.mapper.CategoryMapper;
import com.seller.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public BaseResponse<List<Category>> getCategoryList() {
        return BaseResponse.ok(categoryMapper.selectList(null));
    }
}
