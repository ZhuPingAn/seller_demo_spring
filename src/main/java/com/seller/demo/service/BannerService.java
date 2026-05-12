package com.seller.demo.service;

import com.seller.demo.entity.Banner;
import com.seller.demo.entity.BaseResponse;

import java.util.List;

public interface BannerService {
    BaseResponse<List<Banner>> bannerList() throws Exception;
}
