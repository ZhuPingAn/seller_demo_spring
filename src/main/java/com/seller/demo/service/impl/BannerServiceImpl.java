package com.seller.demo.service.impl;
/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:27
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:27
 * @Description: banner接口实现
 */

import com.seller.demo.entity.Banner;
import com.seller.demo.entity.BaseResponse;
import com.seller.demo.mapper.BannerMapper;
import com.seller.demo.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BannerServiceImpl implements BannerService {

    @Autowired
    private BannerMapper bannerMapper;

    @Override
    public BaseResponse<List<Banner>> bannerList() throws Exception {
        return BaseResponse.ok(bannerMapper.selectList(null));
    }
}
