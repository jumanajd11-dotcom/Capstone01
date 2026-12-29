package com.example.Capstone01.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @NotEmpty(message = "id is required! ")
    private String id;

    @NotEmpty(message = "name is required! ")
    @Size(min = 4, message = "name must be more than 3 length. ")
    private String name;

    @NotNull(message = "price is required! ")
    @Positive(message = "price must be positive number. ")
    private Integer price;

    @NotEmpty(message = "categoryID is required! ")
    private String categoryID;
}
