package com.itxinfei.taxi.admin;

import org.springframework.cloud.client.discovery.event.HeartbeatEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CustomEvent {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CustomEvent.class);

	@EventListener
	public void listen(HeartbeatEvent e) {
		log.info("{}", e.getSource()+"  admin 监控");
		//发送邮件，短信，电话。
	}
}