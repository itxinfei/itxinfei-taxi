package com.itxinfei.taxi.listen.service;

import com.itxinfei.taxi.listen.response.PreGrabResponse;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface ListenService {
    /**
     *
     * @param driverId
     * @return
     */
    public PreGrabResponse listen(int driverId);
}
