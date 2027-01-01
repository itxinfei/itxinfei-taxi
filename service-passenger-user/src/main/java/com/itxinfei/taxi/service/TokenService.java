package com.itxinfei.taxi.service;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface TokenService {
    /**
     * 生成token
     *
     * @param subject
     * @return
     */
    public String createToken(String subject);
}
