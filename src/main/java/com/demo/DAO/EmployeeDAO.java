package com.demo.DAO;

import com.demo.model.Employee;

public interface EmployeeDAO {

    boolean register(Employee employee) throws Exception;

    Employee findByEmail(String email) throws Exception;

    Employee getEmployeeById(int id) throws Exception;
}

