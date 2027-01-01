package com.itxinfei.taxi.service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.common.dto.verificationcode.VerifyCodeResponse;
/**
 * @author itxinfei（心飞为你飞）
 */
public interface VerifyCodeService {

    /**
     * 根据身份和手机号生成验证码
     * @param identity
     * @param phoneNumber
     * @return
     */
    public ResponseResult<VerifyCodeResponse> generate(int identity , String phoneNumber);

    /**
     * 校验身份，手机号，验证码的合法性
     * @param identity
     * @param phoneNumber
     * @param code
     * @return
     */
    public ResponseResult verify(int identity,String phoneNumber,String code);
}
