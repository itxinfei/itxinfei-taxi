package com.itxinfei.taxi.order.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.order.service.GrabService;
import com.itxinfei.taxi.order.service.OrderService;

@Service("grabNoLockService")
public class GrabNoLockServiceImpl implements GrabService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GrabNoLockServiceImpl.class);

    @Autowired
    OrderService orderService;

    @Override
    public ResponseResult grabOrder(int orderId, int driverId) {

        try {
            log.info("司机:{} 执行抢单逻辑", driverId);

            boolean b = orderService.grab(orderId, driverId);
            if (b) {
                log.info("司机:{} 抢单成功", driverId);
            } else {
                log.info("司机:{} 抢单失败", driverId);
            }
            
        } finally {


        }

        return null;
    }

}
