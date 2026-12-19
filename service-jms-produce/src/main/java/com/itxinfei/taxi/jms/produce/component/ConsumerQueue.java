package com.itxinfei.taxi.jms.produce.component;

import org.springframework.stereotype.Component;

/**
 * 消息消費者(Queue模式)
 */
@Component
public class ConsumerQueue {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ConsumerQueue.class);
    /**
     * 使用JmsListener配置消费者监听的队列，其中text是接收到的消息
     */
//   @JmsListener(destination = "ActiveMQQueue",containerFactory = "jmsListenerContainerQueue")
    public void receiveQueue(String text) {
        log.info("消息消費者收到的报文为:{}", text);
    }
}
