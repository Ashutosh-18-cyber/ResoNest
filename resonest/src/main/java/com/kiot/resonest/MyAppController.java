package com.kiot.resonest;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyAppController {


    @GetMapping("/home")
    public String homePage(){

        return "HomePage";
    }
}
