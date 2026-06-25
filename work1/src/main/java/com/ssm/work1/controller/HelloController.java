package com.ssm.work1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
    @GetMapping("/")
    public ModelAndView index(){
        ModelAndView mv=new ModelAndView("index");
        mv.addObject("msg","hello spring mvc");
        return mv;
    }
}
