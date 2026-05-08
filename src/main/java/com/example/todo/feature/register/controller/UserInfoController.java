package com.example.todo.feature.register.controller;

import com.example.todo.feature.register.entity.UserInfo;
import com.example.todo.feature.register.service.UserInfoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class UserInfoController {

    @Autowired
    UserInfoService userInfoService;

    @RequestMapping("/")
    public String loadForm(Model model) {
        model.addAttribute("userInfo", new UserInfo());
        return "register";
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(@ModelAttribute @Valid UserInfo userInfo, BindingResult result){
        if(result.hasErrors()){
            return "register";
        }

        userInfoService.register(userInfo);
        return "success";
    }

    // todo
    /*
    complete full CRUD operation
     */
}
