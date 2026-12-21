package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/abc")
public class MethodController {

    @RequestMapping(method = RequestMethod.GET)
    public String getMethod1() {
        System.out.println("this is get");
        return "success";
    }

    @RequestMapping(method = RequestMethod.POST)
    public String getMethod2() {
        System.out.println("this is post");
        return "success";
    }

    @RequestMapping(method = RequestMethod.PUT)
    public String getMethod3() {
        System.out.println("this is put");
        return "success";
    }
}
