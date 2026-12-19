package com.itxinfei.taxi.common.dto.passengeruser;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * @author itxinfei
 */
@Data
public class LoginRequest {

    @NotBlank
    private String passengerPhone;

}

