package com.gcp.gcpProject1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {


    @GetMapping("/")
    public String helloWorld(){
        return "Hello World from GCP!....... Ahmmm Shreya's first step in GCP Practical World";
    }

    @GetMapping("/health")
    public String checkHealth(){
        return "I am running fine .... bcz u know the dveloper";
    }
}
