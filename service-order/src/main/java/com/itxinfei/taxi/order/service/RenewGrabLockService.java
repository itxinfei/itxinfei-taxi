package com.itxinfei.taxi.order.service;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface RenewGrabLockService {

    /**
     * 续约
     * @param key
     * @param value
     * @param time
     */
    public void renewLock(String key , String value , int time);
}
