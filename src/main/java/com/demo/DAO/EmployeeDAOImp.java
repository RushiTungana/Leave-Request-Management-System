package com.demo.DAO;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.demo.model.Employee;
import com.demo.utility.DBConnection;

public class EmployeeDAOImp implements EmployeeDAO {

    @Override
    public boolean register(Employee e) throws Exception {

        String sql = "INSERT INTO employees(fullname,email,password,contact,department,role) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getFullname());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getPassword());
            ps.setString(4, e.getContact());
            ps.setString(5, e.getDepartment());
            ps.setString(6, "EMPLOYEE");

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Employee findByEmail(String email) throws Exception {

        String sql = "SELECT * FROM employees WHERE email=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }
        }

        return null;
    }

    @Override
    public Employee getEmployeeById(int id) throws Exception {

        String sql = "SELECT * FROM employees WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }
        }

        return null;
    }

    private Employee mapEmployee(ResultSet rs) throws Exception {

        Employee e = new Employee();

        e.setId(rs.getInt("id"));
        e.setFullname(rs.getString("fullname"));
        e.setEmail(rs.getString("email"));
        e.setPassword(rs.getString("password"));
        e.setContact(rs.getString("contact"));
        e.setDepartment(rs.getString("department"));
        e.setRole(rs.getString("role"));

        return e;
    }
}
