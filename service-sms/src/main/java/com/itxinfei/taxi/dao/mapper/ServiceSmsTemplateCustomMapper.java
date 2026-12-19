package com.itxinfei.taxi.dao.mapper;

import com.itxinfei.taxi.dao.entity.ServiceSmsTemplate;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ServiceSmsTemplateCustomMapper extends ServiceSmsTemplateMapper {

    ServiceSmsTemplate selectByTemplateId(String templateId);

}
