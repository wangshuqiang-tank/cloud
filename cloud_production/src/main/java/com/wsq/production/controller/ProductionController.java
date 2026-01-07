package com.wsq.production.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/production/all")
public class ProductionController {

    @GetMapping("/getMysql")
    public String getMysql(@RequestParam("id")String id, HttpServletRequest request) throws InterruptedException {

//        throw new RuntimeException("异常了");
//        Thread.sleep(5000);

        System.out.println("产品被远程调用："+id);
        String header = request.getHeader("X-Token");
        System.out.println("hello...token=["+header+"]");

        TimeUnit.SECONDS.sleep(2);
        return id;
    }
}
