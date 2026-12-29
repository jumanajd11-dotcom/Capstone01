package com.example.Capstone01.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @NotEmpty(message = "id is required!")
    private String id;

    @NotEmpty(message = "username is required!")
    @Size(min= 6, message = "username must be more then 5 length.")
    private String username;

    @NotEmpty(message = "password is required!")
    @Size(min = 7, message = "password must be more then 6 length.")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{7,}$", message = "password must have to be characters and digits.")
    private String password;

    @NotEmpty(message = "email is required!")
    @Email(message = "email not valid!")
    private String email;

    @NotEmpty(message = "role is required!")
    @Pattern(regexp = "^(Admin|Customer)$", message = "role have to be (Admin or Customer) only.")
    private String role;

    @NotNull(message = "balance is required!")
    @Positive(message = "balance only positive number")
    private Integer balance;
}
