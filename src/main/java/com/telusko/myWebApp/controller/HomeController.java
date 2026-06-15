package com.telusko.myWebApp.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Controller
public class HomeController {
    @RequestMapping("/")
//    @ResponseBody
    public String greet(){
        return "Hello from Home PAGE !!! -----";
    }
}
