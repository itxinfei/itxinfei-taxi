package com.itxinfei.taxi.request;

import lombok.Data;
/**
 * @author itxinfei（心飞为你飞）
 */
@Data
public class CodeVerifyRequest {

	private int identity;

	private String phoneNumber;
	
	private String code;
}
