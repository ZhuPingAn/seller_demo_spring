package com.seller.demo.service;

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Category;

import java.util.List;

public interface CategoryService {
    BaseResponse<List<Category>> getCategoryList();
}
