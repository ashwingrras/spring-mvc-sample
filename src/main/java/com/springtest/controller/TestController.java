package com.springtest.controller;


import com.springtest.model.Users;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class TestController
{
    @RequestMapping("/test") // GET method
    public String showTestPage(){
        System.out.println(" at showTestPage, at TestController ");
        return "index-mvc"; // jsp page
    }

    @RequestMapping("/page1") // GET method
    public String showPage1(){
        System.out.println(" at showTestPage, at TestController ");
        return "index-mvc"; // jsp page
    }

    @RequestMapping(value="/save",method = RequestMethod.POST)
    public String save()
    {
        return "page1";
    }

    @RequestMapping(value="/save2")
    public String save2()
    {
        return "page1";
    }

}

