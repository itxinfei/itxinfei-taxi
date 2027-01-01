package com.itxinfei.taxi.passenger.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.itxinfei.taxi.common.dto.ResponseResult;
import com.itxinfei.taxi.common.dto.order.ForecastRequest;
import com.itxinfei.taxi.common.dto.order.ForecastResponse;
import com.itxinfei.taxi.passenger.annotation.ExcudeFeignConfig;
import com.itxinfei.taxi.passenger.feign.config.FeignAuthConfiguration;

/**
 * 
 * @author itxinfei（心飞为你飞）
 *
 */
//@FeignClient(name = "service-valuation",configuration = FeignAuthConfiguration.class)
@FeignClient(name = "service-valuation")
public interface ServiceForecast {
	
	@RequestMapping(value = "/forecast/single",method = RequestMethod.POST)
	public ResponseResult<ForecastResponse> forecast(@RequestBody ForecastRequest forecastRequest);
	
}
