package com.scu.mssp.service2.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient (name = "mssp-service-1")
public interface Service1Client {

    @GetMapping ("/test1")
    String test1();
}
