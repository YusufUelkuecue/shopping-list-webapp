package com.liste.springbootlisteapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/de/hello")
    public String hello(){
        return "Rest-Controller: Guten Tag Yusuf, was kann ich für dich tun.";
    }

    @GetMapping("/en/hello")
    public String helloEng(){
        return "Rest-Controller: Hello Yusuf!";
    }

    @GetMapping("fr/hello")
    public String helloFR(){
        return "Rest-Controller: Bonjour Yusuf!";
    }

}
