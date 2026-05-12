package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:05
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:05
 * @Description: 基础返回
 */

import lombok.Data;

@Data
public class BaseResponse<T>{
    private int code;
    private String msg;
    private T data;

    public static <T> BaseResponse<T> ok(T data){
        BaseResponse<T> r = new BaseResponse<>();
        r.setCode(200);
        r.setMsg("成功");
        r.setData(data);
        return r;
    }

    public static <T> BaseResponse<T> ok(){
        return ok(null);
    }

    public static <T> BaseResponse<T> fail(String msg){
        BaseResponse<T> r = new BaseResponse<>();
        r.setCode(500);
        r.setMsg(msg);
        return r;
    }
}
