package com.itxinfei.taxi.order.service.impl;

import java.util.concurrent.TimeUnit;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.common.entity.OrderLock;
import com.itxinfei.taxi.order.lock.MysqlLock;
import com.itxinfei.taxi.order.lock.RedisLock;
import com.itxinfei.taxi.order.service.GrabService;
import com.itxinfei.taxi.order.service.OrderService;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service("grabRedisRedissonService")
public class GrabRedisRedissonServiceImpl implements GrabService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GrabRedisRedissonServiceImpl.class);

    @Autowired
    RedissonClient redissonClient;

    @Autowired
    OrderService orderService;

    @Override
    public ResponseResult grabOrder(int orderId, int driverId) {
        //生成key
        String lock = "order_" + (orderId + "");

        RLock rlock = redissonClient.getLock(lock.intern());


        try {
            // 此代码默认 设置key 超时时间30秒，过10秒，再延时
            rlock.lock();
            log.info("司机:{} 执行抢单逻辑", driverId);

            boolean b = orderService.grab(orderId, driverId);
            if (b) {
                log.info("司机:{} 抢单成功", driverId);
            } else {
                log.info("司机:{} 抢单失败", driverId);
            }

        } finally {
            rlock.unlock();
        }
        return null;
    }
}
