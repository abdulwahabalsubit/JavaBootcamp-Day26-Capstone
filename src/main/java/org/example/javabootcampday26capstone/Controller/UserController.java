package org.example.javabootcampday26capstone.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.ApiResponse.ApiResponse;
import org.example.javabootcampday26capstone.Model.User;
import org.example.javabootcampday26capstone.Service.MerchantStockService;
import org.example.javabootcampday26capstone.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final MerchantStockService merchantStockService;


    @GetMapping("/get")
    public ResponseEntity<?> getUser() {
        ArrayList<User> users = userService.getUsers();
        if (!users.isEmpty()) {
            return ResponseEntity.status(200).body(users);
        }
        return ResponseEntity.status(400).body(new ApiResponse("user list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = userService.updateUser(id, user);
        if (isUpdate)
            return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
        else
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        boolean isDeleted = userService.deleteUser(id);
        if (isDeleted)
            return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }

    @PutMapping("/buy/{userid}/{productid}/{merchantid}")
    public ResponseEntity<?> buyProduct(@PathVariable String userid, @PathVariable String productid, @PathVariable String merchantid) {
        String result = merchantStockService.bayProductFromUserDirectly(userid, productid, merchantid);
        if (result.equals("purchased")) {
            return ResponseEntity.status(200).body(new ApiResponse("product purchased successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    @PutMapping("/add-balance/{id}/{amount}")
    public ResponseEntity<?> addBalance(@PathVariable String id, @PathVariable double amount) {
        String result = userService.addBalance(id, amount);
        if (result.equals("fail")) {
            return ResponseEntity.status(400).body(new ApiResponse("the amount should by grater than zero(0)"));
        } else if (result.equals("updated")) {
            return ResponseEntity.status(200).body(new ApiResponse("balance added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }

}