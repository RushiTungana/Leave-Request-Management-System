package com.demo.service;



import com.demo.model.Employee;
import com.demo.exception.DuplicateEmailException;
import com.demo.exception.InvalidCredentialException;
import com.demo.exception.LeaveException;

public interface EmployeeService {

    void register(Employee employee)
            throws DuplicateEmailException, LeaveException;

    Employee login(String email, String password)
            throws InvalidCredentialException, LeaveException;
}
