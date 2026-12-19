package com.itxinfei.taxi.service;


import com.itxinfei.taxi.common.dto.sms.SmsSendRequest;

/**
 * @author itxinfei
 */
public interface AliService {
    /**
     * 发送短信
     *
     * @param request
     * @return
     */
    public int sendSms(SmsSendRequest request);
}
