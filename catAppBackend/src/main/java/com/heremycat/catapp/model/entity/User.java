package com.heremycat.catapp.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;


@Entity
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userName;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;

    @Size(max = 200)
    private String bio;

    private String profileImageUrl;
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Role role;


    //getters
    public Long getId(){return id;}
    public String getUserName(){return userName;}
    public String getEmail(){return email;}
    public String getPassword(){return password;}
    public String getBio(){return bio;}
    public LocalDateTime getCreatedAt(){return createdAt;}

    //setters
    public void setUserName(String userName){
        this.userName = userName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setBio(String bio){
        this.bio = bio;
    }
    public void setProfileImageUrl(String profileImageUrl){
        this.profileImageUrl = profileImageUrl;
    }
    public void setCreatedAt (LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
}
