package com.itxinfei.taxi.dao;

import com.itxinfei.taxi.dao.entity.ServiceSmsRecord;
import com.itxinfei.taxi.dao.mapper.ServiceSmsRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class SmsDao {
	
	@Autowired
	private ServiceSmsRecordMapper serviceSmsRecordMapper;
	
	public int insert(ServiceSmsRecord serviceSmsRecord) {
		
		return serviceSmsRecordMapper.insertSelective(serviceSmsRecord);
	}
}
