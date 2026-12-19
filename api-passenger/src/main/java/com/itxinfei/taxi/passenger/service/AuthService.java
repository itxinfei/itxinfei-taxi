package com.itxinfei.taxi.passenger.service;

import com.itxinfei.taxi.common.dto.ResponseResult;

public interface AuthService {

    public ResponseResult auth(String passengerPhone, String code);
}
