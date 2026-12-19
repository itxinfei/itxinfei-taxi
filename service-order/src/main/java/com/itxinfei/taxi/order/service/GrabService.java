package com.itxinfei.taxi.order.service;

import com.itxinfei.taxi.common.dto.ResponseResult;

/**
 * @author itxinfei
 */
public interface GrabService {

    /**
     * 司机抢单
     * @param orderId
     * @param driverId
     * @return
     */
    public ResponseResult grabOrder(int orderId , int driverId);
}
