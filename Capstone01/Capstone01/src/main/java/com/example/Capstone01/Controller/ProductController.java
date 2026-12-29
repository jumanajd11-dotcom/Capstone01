package com.example.Capstone01.Controller;

import com.example.Capstone01.Api.ApiResponse;
import com.example.Capstone01.Model.Product;
import com.example.Capstone01.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    //point 1: Get
    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    //point 2: Add
    @PostMapping("/add")
    public ResponseEntity<?> addProducts(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        productService.addProducts(product);
        return ResponseEntity.status(200).body(new ApiResponse("added product successfully"));
    }

    //point 3: Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProducts(@PathVariable String id,@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(productService.updateProducts(id,product)) {
            return ResponseEntity.status(200).body(new ApiResponse("updated product successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("product id not found"));
    }

    //point 4: Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProducts(@PathVariable String id){
       if(productService.deleteProducts(id)) {
           return ResponseEntity.status(200).body(new ApiResponse("deleted product successfully"));
       }
        return ResponseEntity.status(400).body(new ApiResponse("product id not found"));
    }

    //point 5: Get product by id
    @GetMapping("/get-product-by-id/{id}")
    public ResponseEntity<?> getProductById(@PathVariable String id){
        Product product = productService.getProductById(id);
        if(product == null){
            return ResponseEntity.status(400).body(new ApiResponse("product id not found"));
        }
        return ResponseEntity.status(200).body(product);
    }

    //extra endpoint 1: Find the cheapest price for every product in the basket
    @PostMapping("/cheapest-basket")
    public ResponseEntity<?> cheapestBasket(@RequestBody ArrayList<String> productNames){
        ArrayList<String> basket = productService.cheapestBasket(productNames);
        if(basket.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("basket is empty"));
        }
        return ResponseEntity.status(200).body(basket);
    }

    //extra endpoint 2: Get products within a price range (min - max)
    @GetMapping("/get-price/{min}/{max}")
    public ResponseEntity<?> getProductByPrice(@PathVariable Integer min, @PathVariable Integer max){
        ArrayList<Product> result = productService.getProductByPrice(min, max);
        if(result == null){
            return ResponseEntity.status(400).body(new ApiResponse("min price is more than max price"));
        }
        if(result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no product found in this price range"));
        }
        return ResponseEntity.status(200).body(result);
    }

    //extra endpoint 3: Compare the same product between merchants
    @GetMapping("/compare/{name}")
    public ResponseEntity<?> compareProduct(@PathVariable String name){
        ArrayList<String> result = productService.compareProduct(name);
        if(result.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no merchant sells this product"));
        }
        return ResponseEntity.status(200).body(result);
    }

    //extra endpoint 4: Get the position of the merchant's price among products with the same name
    @GetMapping("/price-position/{productId}")
    public ResponseEntity<?> pricePosition(@PathVariable String productId){
        String position = productService.pricePosition(productId);
        if(position == null){
            return ResponseEntity.status(400).body(new ApiResponse("product id not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse(position));
    }
}
