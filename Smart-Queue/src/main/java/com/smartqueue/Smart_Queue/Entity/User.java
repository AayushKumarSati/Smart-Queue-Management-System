package com.smartqueue.Smart_Queue.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.smartqueue.Smart_Queue.Enums.Roles;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The Name is Required")
    private String name;

    @NotBlank(message = "The Mobile Number is Required")
    @Size(min = 10, max = 10,
            message = "Mobile number must be exactly 10 digits")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Mobile number must contain only 10 digits")
    @Column(unique = true, nullable = false, length = 10)
    private String mobile;

    @NotBlank(message = "The Email is Required")
    @Email(message = "Please provide a valid email")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "The Password is Required")
    @Size(min = 6)
    @JsonIgnore //this annotations  used for don't show the password hash from the users
    private String password;

    //replace it into actual role entity
    //@Enumerated(EnumType.STRING)
    //@Column(nullable = false)
    //private Roles role;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id")
    private Role role;

    public User() {
    }

    public User(Long id, String name, String mobile, String email, String password, Role role) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
