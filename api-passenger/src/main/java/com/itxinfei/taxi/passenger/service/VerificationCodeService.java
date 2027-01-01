package com.itxinfei.taxi.passenger.service;

import com.itxinfei.taxi.common.dto.ResponseResult;
/**
 * 	验证码服务
 * @author itxinfei（心飞为你飞）
 *
 */
public interface VerificationCodeService {
	/**
	 * 	获取验证码
	 * @param phonenumber
	 * @return
	 */
	public String getCode(String phonenumber);
	
	/**
	 * 	校验验证码
	 * @param phonenumber
	 * @param code
	 * @return
	 */
	public String checkCode(String phonenumber,String code);
}
