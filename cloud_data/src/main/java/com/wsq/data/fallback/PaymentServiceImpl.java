package com.wsq.data.fallback;

import com.alibaba.fastjson.JSONObject;
import com.wsq.data.feign.DataProductionFeignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


/**
 *
 */
@Slf4j
@Component
public class PaymentServiceImpl implements DataProductionFeignService {


    @Override
    public String getProduction(String id) {
        JSONObject data = new JSONObject();
        data.put("code","414");
        data.put("msg","Fallback回滚");
        return data.toJSONString();
    }

    @Override
    public String getProduction2(String id) {
        JSONObject data = new JSONObject();
        data.put("code","414");
        data.put("msg","Fallback回滚");
        return data.toJSONString();
    }
}
