package com.itxinfei.taxi.service.impl;

import com.itxinfei.taxi.common.util.JwtUtil;
import com.itxinfei.taxi.service.TokenService;

import java.util.Date;

/**
 * @author itxinfei（心飞为你飞）
 */
public class TokenServiceImpl implements TokenService {

    /**
     * 生成token
     *
     * @param subject
     * @return
     */
    @Override
    public String createToken(String subject) {
        String jwtStr = JwtUtil.createToken(subject, new Date());
        //存缓存，设置过期时间
        return null;
    }
}
