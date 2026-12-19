package com.itxinfei.taxi.order.service.impl;

import com.itxinfei.taxi.common.entity.Order;
import com.itxinfei.taxi.order.dao.OrderMapper;
import com.itxinfei.taxi.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(OrderServiceImpl.class);

    @Autowired
    private OrderMapper mapper;

    public boolean grab(int orderId, int driverId) {
        Order order = mapper.selectByPrimaryKey(orderId);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            log.error("线程休眠被中断", e);
        }
        if (order.getStatus().intValue() == 0) {
            order.setStatus(1);
            mapper.updateByPrimaryKeySelective(order);

            return true;
        }
        return false;

    }
}
