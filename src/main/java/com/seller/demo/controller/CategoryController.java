package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 15:10
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 15:10
 * @Description:
 */

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Category;
import com.seller.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public BaseResponse<List<Category>> list(){
        return categoryService.getCategoryList();
    }
}
