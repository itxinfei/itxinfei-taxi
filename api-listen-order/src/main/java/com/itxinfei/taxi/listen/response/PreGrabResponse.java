package com.itxinfei.taxi.listen.response;

import lombok.Data;

/**
 * @author itxinfei
 */
@Data
public class PreGrabResponse {

    private int orderId;

    private String startAddress;

    private String endAddress;


}
