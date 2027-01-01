package com.itxinfei.taxi.order.service.impl;

import com.itxinfei.taxi.common.constant.RedisKeyConstant;
import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.order.service.GrabService;
import com.itxinfei.taxi.order.service.OrderService;

import org.redisson.RedissonRedLock;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service("grabRedisRedissonRedLockLockService")
public class GrabRedisRedissonRedLockLockServiceImpl implements GrabService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GrabRedisRedissonRedLockLockServiceImpl.class);

    @Autowired
    private RedissonClient redissonRed1;

    @Autowired
    private RedissonClient redissonRed2;

    @Autowired
    private RedissonClient redissonRed3;

    @Autowired
    OrderService orderService;

    @Override
    public ResponseResult grabOrder(int orderId, int driverId) {
        //生成key
        String lockKey = (RedisKeyConstant.GRAB_LOCK_ORDER_KEY_PRE + orderId).intern();
        //redisson锁 哨兵
//        RLock rLock = redisson.getLock(lockKey);
//        rLock.lock();

        //redisson锁 单节点
//        RLock rLock = redissonRed1.getLock(lockKey);

        //红锁
        RLock rLock1 = redissonRed1.getLock(lockKey);
        RLock rLock2 = redissonRed2.getLock(lockKey);
        RLock rLock3 = redissonRed2.getLock(lockKey);
        RedissonRedLock rLock = new RedissonRedLock(rLock1, rLock2, rLock3);

        rLock.lock();

        try {
            // 此代码默认 设置key 超时时间30秒，过10秒，再延时
            log.info("司机:{} 执行抢单逻辑", driverId);

            boolean b = orderService.grab(orderId, driverId);
            if (b) {
                log.info("司机:{} 抢单成功", driverId);
            } else {
                log.info("司机:{} 抢单失败", driverId);
            }

        } finally {
            rLock.unlock();
        }
        return null;
    }
}
