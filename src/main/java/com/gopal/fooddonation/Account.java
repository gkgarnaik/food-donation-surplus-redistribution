package com.gopal.fooddonation;
import jakarta.persistence.*;
@Entity public class Account { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(unique=true,nullable=false) public String email; public String passwordHash; public String role; }
