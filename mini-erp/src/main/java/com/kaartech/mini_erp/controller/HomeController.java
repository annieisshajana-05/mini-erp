package com.kaartech.mini_erp.controller;

import com.kaartech.mini_erp.entity.Employee;
import com.kaartech.mini_erp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("employee", new Employee());
        model.addAttribute("employees", employeeService.getAllEmployees());

        return "index";
    }
}
