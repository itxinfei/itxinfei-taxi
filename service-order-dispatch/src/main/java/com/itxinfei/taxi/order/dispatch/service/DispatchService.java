package com.itxinfei.taxi.order.dispatch.service;

import com.itxinfei.taxi.common.dto.ResponseResult;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface DispatchService {

    /**
     * 将指定订单拍给多个司机
     *
     * @param orderId
     * @param driverIdList
     * @return
     */
    public ResponseResult dispatch(int orderId, List<Integer> driverIdList);
}
