package com.itxinfei.taxi.service;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.dao.entity.PassengerUserInfo;

public interface ServicePassengerUserInfoService {

    public ResponseResult<PassengerUserInfo> login(String passengerPhone);

}
