package com.savequest.userservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    private int totalPoints = 0;

    public User() {}

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getTotalPoints() { return totalPoints; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}