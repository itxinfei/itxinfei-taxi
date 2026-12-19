package com.itxinfei.taxi.passenger.service;

import com.itxinfei.taxi.common.dto.ResponseResult;
/**
 * @author itxinfei
 */
public interface ShortMsgService {
	/**
	 * 发送验证码
	 * @param phonenumber
	 * @param code
	 * @return
	 */
	ResponseResult send(String phonenumber,String code);
	
	
}
