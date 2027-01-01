package com.itxinfei.taxi.passenger.fallback;

import com.itxinfei.taxi.common.dto.sms.SmsSendRequest;
import org.springframework.stereotype.Component;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.passenger.feign.SmsClient;
/**
 * @author itxinfei（心飞为你飞）
 */
@Component
public class SmsClientFallback implements SmsClient {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SmsClientFallback.class);

//	@Autowired
//	private StringRedisTemplate redisTemplate;
	
	@Override
	public ResponseResult sendSms(SmsSendRequest smsSendRequest) throws Exception{
		log.info("不好意思，我熔断了");
		
//		String key = "service-sms";
//		String noticeString = redisTemplate.opsForValue().get(key);
//		if(StringUtils.isBlank(noticeString)) {
//			发送短信，或者调用电话接口
//			redisTemplate.opsForValue().set(key, "notice", 30, TimeUnit.SECONDS);
//
//		}else {
//		}
		throw new RuntimeException("异常");
//		return ResponseResult.fail(-3, "feign熔断");
	}

}
