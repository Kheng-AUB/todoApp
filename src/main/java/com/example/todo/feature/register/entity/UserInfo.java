package com.example.todo.feature.register.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TBL_USER_INFO")
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Username is required!")
    @Size(min = 2, max = 20, message = "Username must be between 2 and 20 characters")
    @Column(unique = true)
    private String userName;

    @NotNull(message = "Password is Required!")
    @Pattern(regexp = ".*[A-Z].*", message = "Password should contain at least 1 uppercase character!")
    @Pattern(regexp = ".*[a-z].*", message = "Password should contain at least 1 lowercase character!")
    @Pattern(regexp = ".*\\d.*", message = "Password should contain at least 1 number!")
    private String password;

    @Column(nullable = false)
    private boolean isActive = false;

    @NotNull(message = "Email is Required!")
    @Email
    private String email;

    private LocalDateTime inputDate;
    private LocalDateTime updateDate;

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDateTime getInputDate() {
        return inputDate;
    }

    public void setInputDate(LocalDateTime inputDate) {
        this.inputDate = inputDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
