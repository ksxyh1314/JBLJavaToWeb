package org.example.controller;

import org.example.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

@Controller
public class UserController {

    // register.jsp 表单提交到这里，表单字段名与 User 属性名一致，自动封装
    @RequestMapping("registerUser")
    public String register(User u) {
        System.out.println(u.getUsername() + u.getPassword());
        return "success";
    }

    // 访问：http://localhost:8080/getnameandid?id=5566&name=zhangsan
    @RequestMapping("getnameandid")
    public String getusernameandid(@RequestParam("name") String username, int id) {
        System.out.println(username + id);
        return "success01";
    }

    // 访问：http://localhost:8080/getid?userid=5566&username=zhangsan
    @RequestMapping("getid")
    public String getuserid(HttpServletRequest req, Model model) {
        String id = req.getParameter("userid");
        String name = req.getParameter("username");
        System.out.println(name);
        System.out.println(id);
        model.addAttribute("nation", "china");
        model.addAttribute("province", "jiangxi");
        return "success01";
    }
}
