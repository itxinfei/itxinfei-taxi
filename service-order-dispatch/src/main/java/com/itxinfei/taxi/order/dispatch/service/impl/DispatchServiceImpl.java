package com.itxinfei.taxi.order.dispatch.service.impl;

import com.itxinfei.taxi.common.constant.RedisKeyConstant;
import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.order.dispatch.service.DispatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class DispatchServiceImpl implements DispatchService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Override
    public ResponseResult dispatch(int orderId, List<Integer> driverIdList) {
        for (int driverId : driverIdList) {
            redisTemplate.opsForValue().setIfAbsent(RedisKeyConstant.DRIVER_LISTEN_ORDER_PRE + driverId, orderId + "");
        }
        return ResponseResult.success("");
    }
}
