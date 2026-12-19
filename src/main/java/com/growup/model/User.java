package com.growup.model;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
private String name;
@Column(unique=true,nullable=false) private String email;
private String password; private String role;
public User(){} public User(String n,String e,String p,String r){name=n;email=e;password=p;role=r;}
public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getPassword(){return password;} public String getRole(){return role;}
}