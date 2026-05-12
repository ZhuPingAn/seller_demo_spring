package com.seller.demo.service;

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.Product;

import java.util.List;

public interface ProductService {
    BaseResponse<List<Product>> getProductByCategory(Integer categoryId);
    BaseResponse<Product> getProductDetail(Integer id);
    BaseResponse<List<Product>> getRecommendProduct();
}
