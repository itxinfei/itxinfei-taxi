package com.itxinfei.taxi.jms.produce.service;

import jakarta.jms.Destination;

/**
 * @author itxinfei
 */
public interface ProduceService {

    /**
     * 向指定队列发送消息
     */
    public void send(Destination destination, String message);
}

