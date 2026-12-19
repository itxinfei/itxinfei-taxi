package com.itxinfei.taxi.service;

/**
 * @author itxinfei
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
