package org.example.javabootcampday26capstone.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.ApiResponse.ApiResponse;
import org.example.javabootcampday26capstone.Model.Product;
import org.example.javabootcampday26capstone.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProduct() {
        ArrayList<Product> products = productService.getProducts();
        if (!products.isEmpty()) {
            return ResponseEntity.status(200).body(products);
        }
        return ResponseEntity.status(400).body(new ApiResponse("product list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdd = productService.addProduct(product);
        if (isAdd)
            return ResponseEntity.status(200).body(new ApiResponse("product added successfully"));
        else
            return ResponseEntity.status(400).body(new ApiResponse("category not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        String status = productService.updateProduct(id, product);
        if (status.equals("updated"))
            return ResponseEntity.status(200).body(new ApiResponse("product updated successfully"));
        else if (status.equals("category not found"))
            return ResponseEntity.status(400).body(new ApiResponse("category ID not found"));
        return ResponseEntity.status(400).body(new ApiResponse("product not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted)
            return ResponseEntity.status(200).body(new ApiResponse("product deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("product not found"));
    }

    @GetMapping("/get-by-category/{categoryid}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String categoryid) {
        ArrayList<Product> result = productService.getProductsByCategory(categoryid);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("no products found for this category"));
    }

    @GetMapping("/get-by-max-price/{maxprice}")
    public ResponseEntity<?> getProductsByMaxPrice(@PathVariable double maxprice) {
        ArrayList<Product> result = productService.getProductsByMaxPrice(maxprice);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("no products found under this price"));
    }


}

