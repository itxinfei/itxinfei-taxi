package com.itxinfei.taxi.passenger.controller;

import com.itxinfei.taxi.common.dto.ShortMsgRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itxinfei.taxi.common.constant.CommonStatusEnum;
import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.common.util.PhoneUtil;
import com.itxinfei.taxi.passenger.service.ShortMsgService;
import com.itxinfei.taxi.passenger.service.VerificationCodeService;
/**
 * @author itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("/sms")
@Slf4j
public class SmsController {

	@Autowired
	private ShortMsgService shortMsgService;
	
	@Autowired
	private VerificationCodeService verificationCodeService;

	/**
	 * 发送验证码
	 * @param shortMsgRequest
	 * @return
	 *
	 */
	@PostMapping("/verify-code/send")
	public ResponseResult verifyCodeSend(@RequestBody @Validated ShortMsgRequest shortMsgRequest) {
		String phoneNumber = shortMsgRequest.getPhoneNumber();

		//获取验证码-正常代码
//		String code = verificationCodeService.getCode(phoneNumber);
		String code = "010101";
//		log.info("service-verification-code 返回的验证码："+code);
//		return shortMsgService.send(phoneNumber, code);
        return null;
		
	}
	
	
	@Autowired
	private LoadBalancerClient loadBalancerClient;
	
	@GetMapping("/choseServiceName")
	public ResponseResult choseServiceName() {
		String serviceName = "service-sms";
		ServiceInstance si = loadBalancerClient.choose(serviceName);
		log.info("sms节点信息：url:{}", si.getHost()+",port:"+si.getPort());
		
		return ResponseResult.success("");
	}
}
