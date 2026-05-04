package com.savequest.userservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private Integer totalPoints = 0;

    public User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.totalPoints = 0;
    }

    public Long getId() { return id; }

    public String getUsername() { return username; }

    public String getPassword() { return password; }

    public Integer getTotalPoints() { return totalPoints; }

    public void setId(Long id) { this.id = id; }

    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }

    public void setTotalPoints(Integer totalPoints) { this.totalPoints = totalPoints; }
}