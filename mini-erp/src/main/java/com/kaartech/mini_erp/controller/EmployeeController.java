package com.kaartech.mini_erp.controller;

import com.kaartech.mini_erp.entity.Employee;
import com.kaartech.mini_erp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Save Employee
    @PostMapping("/save")
    public String saveEmployee(Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/";
    }

    // Delete Employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
        return "redirect:/";
    }

    // Edit Employee
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Integer id, Model model) {

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);
        model.addAttribute("employees", employeeService.getAllEmployees());

        return "index";
    }

    // Update Employee
    @PostMapping("/update")
    public String updateEmployee(Employee employee) {

        employeeService.updateEmployee(employee);

        return "redirect:/";
    }
}
