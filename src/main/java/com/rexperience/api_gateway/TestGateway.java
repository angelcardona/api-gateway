package com.rexperience.api_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TestGateway {
    
    @GetMapping()
    public String testGAteway() {
        return  "hi from gateway";
    }
    

}
