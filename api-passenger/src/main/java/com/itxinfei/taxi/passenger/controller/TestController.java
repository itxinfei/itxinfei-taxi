package com.itxinfei.taxi.passenger.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itxinfei.taxi.common.dto.ResponseResult;

import net.sf.json.JSONObject;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
/**
 * @author itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("/test")
public class TestController {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TestController.class);

	@Value("${server.port}")
	String port;
	
	@RequestMapping("/hello")
	public String hello() {
		return "api-passenger-hello:"+port;
	}

	/**
	 * 注意是 org.springframework.cloud.client.discovery.DiscoveryClient;不是
	 */
	@Autowired
	private DiscoveryClient client;
	
	@GetMapping("/service-instance/{applicationName}")
	public List<ServiceInstance> getServiceInstance(@PathVariable String applicationName) {
		
		return client.getInstances(applicationName);
		
		
	}
	
	
	@GetMapping("/api1")
	public ResponseResult send(HttpServletRequest request) {
		
		String token = request.getHeader("token");
		String cookie = request.getHeader("Cookie");
		
		log.info("乘客api：token：{}", token);
		log.info("乘客api：cookie：{}", cookie);
		
		JSONObject result = new JSONObject();
		result.put("api-passenger", "乘客api接口服务");
		
		return ResponseResult.success(result);
	}
	
	
}


