package com.itxinfei.taxi.common.dto.passengeruser;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
public class LoginRequest {

    @NotBlank
    private String passengerPhone;

}

