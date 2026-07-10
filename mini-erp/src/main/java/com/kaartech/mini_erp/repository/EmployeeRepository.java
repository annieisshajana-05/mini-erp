package com.kaartech.mini_erp.repository;

import com.kaartech.mini_erp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
