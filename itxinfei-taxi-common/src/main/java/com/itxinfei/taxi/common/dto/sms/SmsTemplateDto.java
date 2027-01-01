package com.itxinfei.taxi.common.dto.sms;

import lombok.Data;

import java.util.Map;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
public class SmsTemplateDto {

	private String id;

	private Map<String, Object> templateMap;

	@Override
	public String toString() {
		return "SmsTemplateDto [id=" + id + ", templateMap=" + templateMap + "]";
	}

}