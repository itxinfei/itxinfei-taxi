package com.itxinfei.taxi.listen.service;

import com.itxinfei.taxi.listen.response.PreGrabResponse;

/**
 * @author itxinfei
 */
public interface ListenService {
    /**
     *
     * @param driverId
     * @return
     */
    public PreGrabResponse listen(int driverId);
}
