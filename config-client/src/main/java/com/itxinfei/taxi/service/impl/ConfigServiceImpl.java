package com.itxinfei.taxi.service.impl;

import com.itxinfei.taxi.service.ConfigService;
import org.springframework.stereotype.Service;

/**
 * @author itxinfei（心飞为你飞）
 */
@Service
public class ConfigServiceImpl implements ConfigService {

    private String env1;

    private String env2;

    @Override
    public String getEnv1() {
        env1 = "env1";
        env2 = "2";
        return env1;
    }

    @Override
    public String getEnv2() {

        return "env2:"+env2;
    }
}
