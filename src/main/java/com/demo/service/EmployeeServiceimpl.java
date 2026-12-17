package com.demo.service;

import java.sql.SQLException;

import com.demo.DAO.EmployeeDAO;
import com.demo.DAO.EmployeeDAOImp;
import com.demo.exception.DuplicateEmailException;
import com.demo.exception.InvalidCredentialException;
import com.demo.exception.LeaveException;
import com.demo.model.Employee;

public class EmployeeServiceimpl implements EmployeeService {

    private EmployeeDAO dao = new EmployeeDAOImp();

    @Override
    public void register(Employee e)
            throws DuplicateEmailException, LeaveException {

        try {

            if (e.getFullname() == null ||
                e.getFullname().trim().length() < 3) {
                throw new LeaveException("Name must contain at least 3 characters.");
            }

            if (e.getEmail() == null ||
                !e.getEmail().matches("^[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                throw new LeaveException("Enter a valid email address.");
            }

            if (e.getPassword() == null ||
                e.getPassword().length() < 8) {
                throw new LeaveException("Password must contain at least 8 characters.");
            }

            if (dao.findByEmail(e.getEmail()) != null) {
                throw new DuplicateEmailException("Email is already registered.");
            }

            dao.register(e);

        } catch (DuplicateEmailException | LeaveException ex) {
            throw ex;
        } catch (Exception ex) {
            if (ex instanceof SQLException &&
                "23000".equals(((SQLException) ex).getSQLState())) {
                throw new DuplicateEmailException("Email is already registered.");
            }
            throw new LeaveException("Registration failed.", ex);
        }
    }

    @Override
    public Employee login(String email, String password)
            throws InvalidCredentialException, LeaveException {

        try {

            if (email == null || password == null ||
                email.isBlank() || password.isBlank()) {
                throw new InvalidCredentialException("Enter email and password.");
            }

            Employee e = dao.findByEmail(email.trim());

            if (e == null || !e.getPassword().equals(password)) {
                throw new InvalidCredentialException("Invalid email or password.");
            }

            return e;

        } catch (InvalidCredentialException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Login failed.", ex);
        }
    }
}
