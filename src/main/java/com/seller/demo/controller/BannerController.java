package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:15
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:15
 * @Description: 轮播图接口
 */

import com.seller.demo.entity.Banner;
import com.seller.demo.entity.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.seller.demo.service.BannerService;

import java.util.List;

@RestController
@RequestMapping("/api/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    /**
     * 获取首页轮播图
     * @return 轮播图片列表
     */
    @GetMapping("/list")
    public BaseResponse<List<Banner>> bannerList() throws Exception{
        return bannerService.bannerList();
    }
}
