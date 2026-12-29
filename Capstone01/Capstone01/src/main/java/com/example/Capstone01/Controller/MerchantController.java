package com.example.Capstone01.Controller;

import com.example.Capstone01.Api.ApiResponse;
import com.example.Capstone01.Model.Merchant;
import com.example.Capstone01.Service.MerchantService;
import com.example.Capstone01.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;
    private final ProductService productService;

    //point 1: Get
    @GetMapping("/get")
    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    //point 2: Add
    @PostMapping("/add")
    public ResponseEntity<?> addMerchants(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantService.addMerchants(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("added merchant successfully"));
    }

    //point 3: Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchants(@PathVariable String id, @RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(merchantService.updateMerchants(id,merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("updated merchant successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchant id not found"));
    }

    //point 4: Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchants(@PathVariable String id){
        if(merchantService.deleteMerchants(id)){
            return ResponseEntity.status(200).body(new ApiResponse("deleted merchant successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchant id not found"));
    }

    //method 5: Get merchants by id
    @GetMapping("/get-merchant-by-id/{id}")
    public ResponseEntity<?> getMerchantById(@PathVariable String id){
        Merchant merchant = merchantService.getMerchantById(id);
        if(merchant==null){
            return ResponseEntity.status(400).body(new ApiResponse("merchant id not found"));
        }
        return ResponseEntity.status(200).body(merchant);
    }

}
