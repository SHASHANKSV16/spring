package com.xworkz.xworkzModule.controller;

import com.xworkz.xworkzModule.dto.LoginDto;
import com.xworkz.xworkzModule.dto.TraineeDto;
import com.xworkz.xworkzModule.service.TraineeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class ModuleController {

    @Autowired
    TraineeService service;

    @GetMapping("signup")
    public String signUp() {
        return "signup";
    }

    @PostMapping("userRegister")
    public String userRegister(@valid TraineeDto dto) {
        System.out.println(dto);
        if (service.validateAndSave(dto)) {
            return "signin";
        } else return "signup";
    }

    @GetMapping("signin")
    public String signin() {
        return "signin";
    }

    @PostMapping("userLogin")
    public String login(LoginDto dto, Model model) {
        TraineeDto traineeDto = service.validateAndLogIn(dto);
        if (traineeDto != null) {
            model.addAttribute("dto", traineeDto);
            return "home";
        } else {
            model.addAttribute("error", "invalid data");
            return "signin";
        }
    }
}
