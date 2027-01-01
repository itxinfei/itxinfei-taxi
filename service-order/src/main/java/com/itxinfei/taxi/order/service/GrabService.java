package com.itxinfei.taxi.order.service;

import com.itxinfei.taxi.common.dto.ResponseResult;

/**
 * @author itxinfei（心飞为你飞）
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
