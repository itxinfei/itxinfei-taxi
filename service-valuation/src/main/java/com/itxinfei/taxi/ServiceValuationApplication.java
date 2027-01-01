package com.itxinfei.taxi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
/**
 * @author itxinfei（心飞为你飞）
 */
@EnableDiscoveryClient
@SpringBootApplication
public class ServiceValuationApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceValuationApplication.class, args);
	}

}

