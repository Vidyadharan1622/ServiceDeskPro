package com.servicedeskpro.model;
import jakarta.persistence.*;
@Entity @Table(name="users") public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role=Role.EMPLOYEE;
 protected AppUser(){} public AppUser(String n,String e,String p,Role r){name=n;email=e.toLowerCase();password=p;role=r;}
 public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getPassword(){return password;} public Role getRole(){return role;}
}
