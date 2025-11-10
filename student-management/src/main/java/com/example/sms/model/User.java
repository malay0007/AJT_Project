package com.example.sms.model;

public class User {
    private Integer id;
    private String username;
    private String fullName;
    private String role;

    public User(Integer id, String username, String fullName, String role) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.role = role;
    }

    public Integer getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
}
