package com.itxinfei.taxi.passenger.fallback;

import com.itxinfei.taxi.common.dto.sms.SmsSendRequest;
import org.springframework.stereotype.Component;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.passenger.feign.SmsClient;

import org.springframework.cloud.openfeign.FallbackFactory;

@Component
public class SmsClientFallbackFactory implements FallbackFactory<SmsClient> {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SmsClientFallbackFactory.class);

	@Override
	public SmsClient create(Throwable cause) {
		return new SmsClient() {
			
			@Override
			public ResponseResult sendSms(SmsSendRequest smsSendRequest) {
				log.info("feign异常：{}", cause);
				return ResponseResult.fail(-3, "feign fallback factory熔断");
			}
		};
	}

}

