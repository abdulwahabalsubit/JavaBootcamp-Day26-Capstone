package org.example.javabootcampday26capstone.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {

    @NotEmpty(message = "ID should be not null")
    private String id;
    @NotEmpty(message = "NAME should be not empty")
    @Size(min = 4, message = "NAME should be grater than 3")
    private String name;
}
