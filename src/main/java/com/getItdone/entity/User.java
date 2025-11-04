package com.getItdone.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String fullName;

@Column(unique = true)
private String email;

@Column(unique = true)
private String mobile;

private String password;

private boolean isMobileVerified;

//@Enumerated(EnumType.STRING)
//private Role role = Role.USER;
}
