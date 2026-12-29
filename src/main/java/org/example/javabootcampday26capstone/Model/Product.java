package org.example.javabootcampday26capstone.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "ID should be not null")
    private String id;
    @NotEmpty(message = "NAME should be not empty")
    @Size(min = 4, message = "NAME should be grater than 3")
    private String name;
    @NotNull(message = "PRICE should be not null")
    @Positive(message = "PRICE should be positive number")
    private double price;
    @NotEmpty(message = "CATEGORYID should be not empty")
    private String categoryId;
}
