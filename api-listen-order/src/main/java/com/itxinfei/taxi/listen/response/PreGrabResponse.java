package com.itxinfei.taxi.listen.response;

import lombok.Data;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
public class PreGrabResponse {

    private int orderId;

    private String startAddress;

    private String endAddress;


}
