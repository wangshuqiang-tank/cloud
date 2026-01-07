package com.wsq.data.feign;

import com.wsq.data.fallback.PaymentServiceImpl;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "cloud-production",fallback = PaymentServiceImpl.class)
public interface DataProductionFeignService {


    @GetMapping("/production/all/getMysql")
    public String getProduction(@RequestParam("id") String id);

    @GetMapping("/production/all/getMysql2")
    public String getProduction2(@RequestParam("id") String id);
}
