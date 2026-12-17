package com.demo.model;

public class Employee {



    private int id;
    private String fullname;
    private String email;
    private String password;
    private String contact;
    private String department;
    private String role;

    public Employee() {
    }

    public Employee(String fullname, String email,
                    String password, String contact,
                    String department) {
        this.fullname = fullname;
        this.email = email;
        this.password = password;
        this.contact = contact;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

