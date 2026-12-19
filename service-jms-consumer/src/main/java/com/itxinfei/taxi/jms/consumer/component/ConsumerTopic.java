package com.itxinfei.taxi.jms.consumer.component;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

/**
 * 消息消費者（TopicM模式）
 */
@Component
public class ConsumerTopic {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ConsumerTopic.class);
    /**
     * 使用JmsListener配置消费者监听的队列，其中text是接收到的消息
     */
    @JmsListener(destination = "ActiveMQTopic", containerFactory = "jmsListenerContainerTopic")
    public void receiveTopic1(String text) {
        log.info("消息消費者收到的Topic1报文为:{}", text);
    }

    @JmsListener(destination = "ActiveMQTopic", containerFactory = "jmsListenerContainerTopic")
    public void receiveTopic2(String text) {
        log.info("消息消費者收到的Topic2报文为:{}", text);
    }
}