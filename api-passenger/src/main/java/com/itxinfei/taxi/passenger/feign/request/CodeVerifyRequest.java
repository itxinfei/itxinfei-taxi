package com.itxinfei.taxi.passenger.feign.request;

import lombok.Data;
/**
 * @author itxinfei
 */
@Data
public class CodeVerifyRequest {

	private int identity;

	private String phoneNumber;
	
	private String code;
}