package com.itxinfei.taxi.order.controller;

import com.itxinfei.taxi.common.dto.BaseResponse;
import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.order.service.GrabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

/**
 * @author itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("/grab")
public class GrabOrderController {

    @Autowired
    // 无锁
//    @Qualifier("grabNoLockService")
    // jvm锁
//    @Qualifier("grabJvmLockService")
    // mysql锁
//    @Qualifier("grabMysqlLockService")
    //单个redisson
    @Qualifier("grabRedisRedissonService")
    // 红锁
//    @Qualifier("grabRedisRedissonRedLockLockService")
    private GrabService grabService;


    @GetMapping("/do/{orderId}")
    public String grab(@PathVariable("orderId") int orderId, int driverId) {
        grabService.grabOrder(orderId, driverId);
        ResponseResult.success(new BaseResponse());
        return "";
    }
}
