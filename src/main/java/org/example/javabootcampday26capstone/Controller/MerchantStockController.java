package org.example.javabootcampday26capstone.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.ApiResponse.ApiResponse;
import org.example.javabootcampday26capstone.Model.MerchantStock;
import org.example.javabootcampday26capstone.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchantstock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock() {
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStocks();
        if (!merchantStocks.isEmpty()) {
            return ResponseEntity.status(200).body(merchantStocks);
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@Valid @RequestBody MerchantStock merchantstock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdd = merchantStockService.addMerchantStock(merchantstock);
        if (isAdd) return ResponseEntity.status(200).body(new ApiResponse("merchantStock added successfully"));
        else return ResponseEntity.status(400).body(new ApiResponse("product or merchant not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @Valid @RequestBody MerchantStock merchantstock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        String isUpdate = merchantStockService.updateMerchantStock(id, merchantstock);
        if (isUpdate.equals("updated"))
            return ResponseEntity.status(200).body(new ApiResponse("merchantStock updated successfully"));
        else if (isUpdate.equals("product not found"))
            return ResponseEntity.status(400).body(new ApiResponse("product not found"));
        else if (isUpdate.equals("merchant not found"))
            return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
        else return ResponseEntity.status(400).body(new ApiResponse("merchantStock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        boolean isDeleted = merchantStockService.deleteMerchantStock(id);
        if (isDeleted) return ResponseEntity.status(200).body(new ApiResponse("merchantStock deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock not found"));
    }

    @GetMapping("/get-merchantstock-by-id/{id}")
    public ResponseEntity<?> getMerchantStockById(@PathVariable String id) {
        MerchantStock merchantStocks = merchantStockService.getMerchantStockById(id);
        if (merchantStocks != null) {
            return ResponseEntity.status(200).body(merchantStocks);
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock list is empty"));
    }

    @GetMapping("/get-merchantstock-by-product/{productid}")
    public ResponseEntity<?> getMerchantStockByProductId(@PathVariable String productid) {
        MerchantStock merchantStocks = merchantStockService.getMerchantStockByProduct(productid);
        if (merchantStocks != null) {
            return ResponseEntity.status(200).body(merchantStocks);
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock list is empty"));
    }

    @GetMapping("/get-merchantstock-by-merchant/{merchantid}")
    public ResponseEntity<?> getMerchantStockByMerchantId(@PathVariable String merchantid) {
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStockByMerchant(merchantid);
        if (!merchantStocks.isEmpty()) {
            return ResponseEntity.status(200).body(merchantStocks);
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock list is empty"));
    }

    @PutMapping("/change-stock-by-productid-and-merchantid/{productid}/{merchantid}/{amount}")
    public ResponseEntity<?> changeStockByProductIdAndMerchantId(@PathVariable String productid, @PathVariable String merchantid, @PathVariable int amount) {

        if (amount < 1) {
            String message = "the amount should be grater than 0";
            return ResponseEntity.status(400).body(message);
        }
        String result = merchantStockService.changeStockByProductOfMerchant(productid, merchantid, amount);
        if (result.equals("update"))
            return ResponseEntity.status(200).body(result);
        else
            return ResponseEntity.status(400).body(result);
    }
}
