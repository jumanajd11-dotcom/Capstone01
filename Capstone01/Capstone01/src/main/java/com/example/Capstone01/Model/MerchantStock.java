package com.example.Capstone01.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "id is required!")
    private String id;

    @NotEmpty(message = "productID is required!")
    private String productID;

    @NotEmpty(message = "merchantID is required!")
    private String merchantID;

    @NotNull(message = "stock is required!")
    @Min(value = 11, message = "stock have to be more then 10 at start")
    private Integer stock;
}
