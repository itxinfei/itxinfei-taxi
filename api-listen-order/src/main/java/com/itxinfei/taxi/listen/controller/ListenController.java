package com.itxinfei.taxi.listen.controller;

import com.itxinfei.taxi.listen.response.PreGrabResponse;
import com.itxinfei.taxi.listen.service.ListenService;
import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("/listen")
public class ListenController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ListenController.class);

    @Autowired
    private ListenService listenService;

    @RequestMapping(value = "/driver/{driverId}",produces = "text/event-stream;charset=utf-8")
    public String getData(@PathVariable("driverId") int driverId){

        log.info("方法进来了{}", Math.random());
        PreGrabResponse preGrabResponse = listenService.listen(driverId);

        return "data:"+ JSONObject.fromObject(preGrabResponse)+"\n\n";
    }
}
