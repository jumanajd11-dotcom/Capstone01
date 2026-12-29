package com.example.Capstone01.Controller;

import com.example.Capstone01.Api.ApiResponse;
import com.example.Capstone01.Model.User;
import com.example.Capstone01.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //point 1: Get
    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    //Point 2: Add
    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUsers(user);
        return ResponseEntity.status(200).body(new ApiResponse("added user successfully"));
    }

    //point 3: Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUsers(@PathVariable String id, @RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(userService.updateUsers(id, user)){
            return ResponseEntity.status(200).body(new ApiResponse("updated users successfully"));
        }
         return ResponseEntity.status(400).body(new ApiResponse("user id not found"));
    }

    //point 4: Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUsers(@PathVariable String id){
        if(userService.deleteUsers(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("deleted users successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("user id not found"));
    }

    //point 5: Get user by id
    @GetMapping("/get-user-by-id/{id}")
    public ResponseEntity<?> getUserById(@PathVariable String id){
        User user = userService.getUserById(id);
        if( user == null){
            return ResponseEntity.status(400).body(new ApiResponse("user id not found"));
        }
        return ResponseEntity.status(200).body(user);
    }

    //point Q12: user buys a product directly.
    @PostMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProducts(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId){
        String result = userService.buyProducts(userId, productId, merchantId);
        if(result.equals("success")){
            return ResponseEntity.status(200).body(new ApiResponse("you bought the product successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    //extra endpoint 5: Add money to the user balance
    @PutMapping("/add-balance/{userId}/{amount}")
    public ResponseEntity<?> addBalance(@PathVariable String userId, @PathVariable Integer amount){
        String result = userService.addBalance(userId, amount);
        if(result.equals("success")){
            return ResponseEntity.status(200).body(new ApiResponse("balance added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    //extra endpoint 6: Admin gifts customers
    @PutMapping("/gift-customers/{adminId}")
    public ResponseEntity<?> giftCustomers(@PathVariable String adminId){
        String result = userService.giftCustomers(adminId);
        if(result.equals("success")){
            return ResponseEntity.status(200).body(new ApiResponse("customers gifted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }

    //extra endpoint 7: Buy a product with 10% discount code
    @PostMapping("/buy-with-discount/{userId}/{productId}/{merchantId}/{code}")
    public ResponseEntity<?> buyWithDiscount(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId, @PathVariable String code){
        String result = userService.buyWithDiscount(userId, productId, merchantId, code);
        if(result.equals("success")){
            return ResponseEntity.status(200).body(new ApiResponse("you bought the product with 10% discount"));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }
}
