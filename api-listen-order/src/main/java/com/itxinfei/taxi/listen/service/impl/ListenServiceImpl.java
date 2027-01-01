package com.itxinfei.taxi.listen.service.impl;

import com.itxinfei.taxi.common.constant.RedisKeyConstant;
import com.itxinfei.taxi.listen.response.PreGrabResponse;
import com.itxinfei.taxi.listen.service.ListenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


import java.util.Random;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class ListenServiceImpl implements ListenService {

    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    @Override
    public PreGrabResponse listen(int driverId) {
//        String key = RedisKeyConstant.DRIVER_LISTEN_ORDER_PRE + driverId;
//        String orderId = redisTemplate.opsForValue().get(key);
//        redisTemplate.delete(key);
        PreGrabResponse preGrabResponse = new PreGrabResponse();
//        try {
//            if (StringUtils.isNotBlank(orderId)){
                preGrabResponse.setEndAddress("终点"+new Random().nextInt());
                preGrabResponse.setStartAddress("起点"+new Random().nextInt());
//                preGrabResponse.setOrderId(Integer.parseInt(orderId));
//            }
//        }catch (Exception e){
//        }finally {
            return preGrabResponse;
//        }


    }
}
