package com.wsq.data.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.wsq.data.feign.DataProductionFeignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DataController {


    @Qualifier("com.wsq.data.feign.DataProductionFeignService")
    @Autowired
    private DataProductionFeignService dataProductionFeignService;


    @GetMapping("ok")
    @SentinelResource(value = "getName",blockHandler = "getNameFallback")
    public String getName(@RequestParam("id") String id){

        String production = dataProductionFeignService.getProduction(id);
        System.out.println("我是调用者："+production);


        return  production;
    }

    public String getNameFallback(String hot1,BlockException e){
        return "系统繁忙，请稍后重试！";
    }

}
