package com.itxinfei.taxi.request;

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
