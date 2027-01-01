package com.itxinfei.taxi.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itxinfei.taxi.common.dto.ResponseResult;

import lombok.extern.slf4j.Slf4j;
import net.sf.json.JSONObject;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

/**
 * @author itxinfei（心飞为你飞）
 */
@Slf4j
@RestController
@RequestMapping("/service-sms-gateway-test")
public class GatewayTestController {

    @GetMapping("/hello")
    public String helloWorld() {
        log.info("service-sms-hello");
        return "service-sms-hello";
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


