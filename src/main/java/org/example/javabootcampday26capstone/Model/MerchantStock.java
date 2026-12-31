package org.example.javabootcampday26capstone.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class MerchantStock {
    @NotEmpty(message = "ID should be not null")
    private String id;
    @NotNull(message = "STOCK should be not empty")
    @Min(value = 11, message = "STOCK should be grater than 10")
    private int stock;
    @NotEmpty(message = "productId should be not null")
    private String productId;
    @NotEmpty(message = "merchantStockId should be not null")
    private String merchantId;
    private int index;
    private String userId;
}
    