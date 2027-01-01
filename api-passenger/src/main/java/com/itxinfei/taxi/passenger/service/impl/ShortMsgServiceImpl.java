package com.itxinfei.taxi.passenger.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.itxinfei.taxi.common.dto.sms.SmsSendRequest;
import com.itxinfei.taxi.common.dto.sms.SmsTemplateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.passenger.feign.SmsClient;
import com.itxinfei.taxi.passenger.service.ShortMsgService;

import net.sf.json.JSONObject;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class ShortMsgServiceImpl implements ShortMsgService {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ShortMsgServiceImpl.class);

	@Autowired
	private SmsClient smsClient;
	
	@Override
//    @Transactional(rollbackFor = Exception.class)
	public ResponseResult send(String phoneNumber, String code) {
		log.info("手机号和验证码：{}", phoneNumber+","+code);
		String serviceName = "SERVICE-SMS";
		String url = "http://"+serviceName+"/send/alisms-template";
		SmsSendRequest smsSendRequest = new SmsSendRequest();
		String[] phoneNumbers = new String[] {phoneNumber};
		smsSendRequest.setReceivers(phoneNumbers);
		
		List<SmsTemplateDto> data = new ArrayList<SmsTemplateDto>();
		SmsTemplateDto dto = new SmsTemplateDto();
		dto.setId("SMS_144145499");
		int templateSize = 1;
		HashMap<String, Object> templateMap = new HashMap<String, Object>(templateSize);
		templateMap.put("code", code);
		dto.setTemplateMap(templateMap);
		data.add(dto);
		
		smsSendRequest.setData(data);
		
		//feign调用
        ResponseResult result = null;
        try {
            result = smsClient.sendSms(smsSendRequest);
        } catch (Exception e) {
            log.error("调用短信服务失败", e);
            throw new RuntimeException("feign 异常");
        }

        log.info("调用短信服务返回的结果{}", JSONObject.fromObject(result));
		return result;
	}

}
