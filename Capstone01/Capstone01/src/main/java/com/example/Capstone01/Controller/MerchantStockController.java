package com.example.Capstone01.Controller;

import com.example.Capstone01.Api.ApiResponse;
import com.example.Capstone01.Model.MerchantStock;
import com.example.Capstone01.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    //point 1: Get
    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    //point 2: Add
    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStocks(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantStockService.addMerchantStocks(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("added MerchantStock successfully"));
    }

    //point 3: Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStocks(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(merchantStockService.updateMerchantStocks(id,merchantStock)){
            return ResponseEntity.status(200).body(new ApiResponse("updated merchantStock successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock id not found"));
    }

    //point 4: Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStocks(@PathVariable String id){
        if(merchantStockService.deleteMerchantStocks(id)){
            return ResponseEntity.status(200).body(new ApiResponse("deleted merchantStock successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("merchantStock id not found"));
    }

    //point Q11: merchant can add more stocks of product to a merchant Stock
    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable Integer amount){
         int result = merchantStockService.addStock(productId, merchantId, amount);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("amount must be more than 0"));
        }
        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("product not found in the stock"));
        }
        if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("this merchant does not have this product"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added to stock successfully"));
    }

    //point 6: Get merchant stock by id
    @GetMapping("/get-merchant-stock-by-id/{productId}/{merchantId}")
    public ResponseEntity<?> getMerchantStockById(@PathVariable String productId, @PathVariable String merchantId){
        MerchantStock merchantStock = merchantStockService.getMerchantStockById(productId,merchantId);
        if(merchantStock==null){
            return ResponseEntity.status(400).body(new ApiResponse("merchantStock id not found"));
        }
        return ResponseEntity.status(200).body(merchantStock);
    }

}
