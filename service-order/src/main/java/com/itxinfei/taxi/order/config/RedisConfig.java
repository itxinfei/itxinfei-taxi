package com.itxinfei.taxi.order.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

/**
 * @author itxinfei（心飞为你飞）
 */
@Component
public class RedisConfig {

    @Autowired
    RedisSentinelProperties properties;
    //以下为redisson锁，哨兵
//    @Bean(name = "redisson")
//    @Order(1)
//    public Redisson getRedisson(){
//
//        Config config = new Config();
//        config.useSentinelServers()
//                .setMasterName(properties.getMasterName())
//                .addSentinelAddress(properties.getAddress())
//                .setDatabase(0);
//        return (Redisson) Redisson.create(config);
//    }
    //以上为redisson 哨兵锁

    /**
     * Redis 地址，统一取 REDIS_HOST / REDIS_PORT 环境变量，默认指向运行环境 192.168.20.88:6379
     */
    @Value("${REDIS_HOST:192.168.20.88}")
    private String redisHost;

    @Value("${REDIS_PORT:6379}")
    private int redisPort;

    //以下为红锁（运行环境只有单实例 Redis，三把锁指向同一实例即可正常加锁）
    @Bean
    public RedissonClient redissonRed1() {
        return createRedissonClient();
    }

    @Bean
    public RedissonClient redissonRed2() {
        return createRedissonClient();
    }

    @Bean
    public RedissonClient redissonRed3() {
        return createRedissonClient();
    }

    private RedissonClient createRedissonClient() {
        Config config = new Config();
        config.useSingleServer().setAddress(redisHost + ":" + redisPort).setDatabase(0);
        return Redisson.create(config);
    }
    //以上为红锁


    // 单个redis
    @Bean
    @ConditionalOnMissingBean(StringRedisTemplate.class)
    public StringRedisTemplate stringRedisTemplate(RedisConnectionFactory redisConnectionFactory) {
        StringRedisTemplate redisTemplate = new StringRedisTemplate();
        redisTemplate.setConnectionFactory(redisConnectionFactory);
        return redisTemplate;

    }

    /**
     * 单个redisson
     *
     * @return
     */
    @Bean
    public RedissonClient redissonClient() {
        return createRedissonClient();
    }
}
