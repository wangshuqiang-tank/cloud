package com.wsq.data.intercepter;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class XtokenRequestIntercepter implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        System.out.println("XtokenRequestIntercepter ...");
        requestTemplate.header("X-Token",
                UUID.randomUUID().toString());
    }
}
