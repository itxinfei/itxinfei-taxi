package com.itxinfei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 心飞网约车-车牌识别服务启动类。
 *
 * <p>并入 itxinfei-taxi 后新增，原 ride 仓 Licenseplate 工程未提供启动类
 * （pom 中 mainClass 指向本类但文件缺失），此处补齐。</p>
 */
@SpringBootApplication
@EnableDiscoveryClient
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}