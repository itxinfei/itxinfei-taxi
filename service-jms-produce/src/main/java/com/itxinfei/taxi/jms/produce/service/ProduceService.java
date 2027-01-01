package com.itxinfei.taxi.jms.produce.service;

import jakarta.jms.Destination;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface ProduceService {

    /**
     * 向指定队列发送消息
     */
    public void send(Destination destination, String message);
}

