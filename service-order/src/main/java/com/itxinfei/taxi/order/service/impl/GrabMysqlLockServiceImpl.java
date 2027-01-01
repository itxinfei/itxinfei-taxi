package com.itxinfei.taxi.order.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.common.entity.OrderLock;
import com.itxinfei.taxi.order.lock.MysqlLock;
import com.itxinfei.taxi.order.service.GrabService;
import com.itxinfei.taxi.order.service.OrderService;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service("grabMysqlLockService")
public class GrabMysqlLockServiceImpl implements GrabService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GrabMysqlLockServiceImpl.class);

    @Autowired
    private MysqlLock lock;

    @Autowired
    OrderService orderService;

    ThreadLocal<OrderLock> orderLock = new ThreadLocal<>();

    @Override
    public ResponseResult grabOrder(int orderId, int driverId) {
        //生成key
        OrderLock ol = new OrderLock();
        ol.setOrderId(orderId);
        ol.setDriverId(driverId);

        orderLock.set(ol);
        lock.setOrderLockThreadLocal(orderLock);
        lock.lock();

        try {
            log.info("司机:{} 执行抢单逻辑", driverId);

            boolean b = orderService.grab(orderId, driverId);
            if (b) {
                log.info("司机:{} 抢单成功", driverId);
            } else {
                log.info("司机:{} 抢单失败", driverId);
            }

        } finally {

            lock.unlock();
        }

        return null;
    }
}
