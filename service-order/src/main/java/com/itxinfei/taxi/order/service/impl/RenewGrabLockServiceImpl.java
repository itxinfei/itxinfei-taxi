package com.itxinfei.taxi.order.service.impl;

import com.itxinfei.taxi.order.service.RenewGrabLockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class RenewGrabLockServiceImpl implements RenewGrabLockService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RenewGrabLockServiceImpl.class);

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Override
    @Async
    public void renewLock(String key, String value, int time) {
        String v = redisTemplate.opsForValue().get(key);
        if (v.equals(value)) {
            int sleepTime = time / 3;
            try {
                Thread.sleep(sleepTime * 1000);
            } catch (InterruptedException e) {
                log.error("线程休眠被中断", e);
            }
            redisTemplate.expire(key, time, TimeUnit.SECONDS);
            renewLock(key, value, time);
        }
    }
}
