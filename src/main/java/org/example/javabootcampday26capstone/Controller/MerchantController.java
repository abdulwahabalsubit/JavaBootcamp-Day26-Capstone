package org.example.javabootcampday26capstone.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.ApiResponse.ApiResponse;
import org.example.javabootcampday26capstone.Model.Merchant;
import org.example.javabootcampday26capstone.Service.MerchantService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchant() {
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        if (!merchants.isEmpty()) {
            return ResponseEntity.status(200).body(merchants);
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchant list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("merchant added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id, @Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = merchantService.updateMerchant(id, merchant);
        if (isUpdate)
            return ResponseEntity.status(200).body(new ApiResponse("merchant updated successfully"));
        else
            return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id) {
        boolean isDeleted = merchantService.deleteMerchant(id);
        if (isDeleted)
            return ResponseEntity.status(200).body(new ApiResponse("merchant deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
    }
}