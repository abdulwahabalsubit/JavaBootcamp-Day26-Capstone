package org.example.javabootcampday26capstone.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty(message = "ID should be not null")
    private String id;
    @NotEmpty(message = "NAME should be not empty")
    @Size(min = 4, message = "USERNAME should be grater than 3")
    private String username;
    @NotEmpty(message = "PASSWORD should be not empty")
    @Size(min = 7, message = "PASSWORD should be grater than 6")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$", message = "PASSWORD should contain characters and digits")
    private String password;
    @NotEmpty(message = "EMAIL should be not empty")
    @Email(message = "EMAIL not match formate email")
    private String email;
    @NotEmpty(message = "ROLE should be not empty")
    @Pattern(regexp = "^(Admin|Customer)$")
    private String role;
    @NotNull(message = "BALANCE should be not null")
    @Positive(message = "BALANCE should be positive number")
    private double balance;
}
