package com.itxinfei.taxi.passenger.service;

import com.itxinfei.taxi.common.dto.order.ForecastRequest;

/**
 * 
 * @author itxinfei（心飞为你飞）
 *
 */
public interface OrderService {
	/**
	 * 根据起止经纬度计算预估价格
	 * @param forecastRequest
	 * @return
	 */
	public Double forecast(ForecastRequest forecastRequest) ;
}
