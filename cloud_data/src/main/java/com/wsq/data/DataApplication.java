package com.wsq.data;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class DataApplication {

    public static void main(String[] args) {
        SpringApplication.run(DataApplication.class, args);
    }

    /**
     * 全局配置feign超时时间，力度小于单个配置
     * @return
     */

//    @Bean
//    public Request.Options options(){
//
//        return new Request.Options(2000,2000);
//    }


}
