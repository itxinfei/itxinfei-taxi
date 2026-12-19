package com.itxinfei.taxi.dao;

import com.itxinfei.taxi.dao.entity.ServiceSmsTemplate;
import com.itxinfei.taxi.dao.mapper.ServiceSmsTemplateCustomMapper;
import com.itxinfei.taxi.dao.mapper.ServiceSmsTemplateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author itxinfei
 */
@Service
public class SmsTemplateDao {
	
	@Autowired
	private ServiceSmsTemplateCustomMapper serviceSmsTemplateCustomMapper;
	
	public ServiceSmsTemplate getByTemplateId(String templateId) {
		return serviceSmsTemplateCustomMapper.selectByTemplateId(templateId);
	}
}
