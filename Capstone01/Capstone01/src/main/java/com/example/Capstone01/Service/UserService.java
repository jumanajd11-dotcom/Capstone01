package com.example.Capstone01.Service;

import com.example.Capstone01.Model.Merchant;
import com.example.Capstone01.Model.MerchantStock;
import com.example.Capstone01.Model.Product;
import com.example.Capstone01.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    //Create new Array List
    ArrayList<User> users = new ArrayList<>();

    //method 1: Get
    public ArrayList<User> getUsers(){return users;}

    //method 2: Add
    public void addUsers(User user) {
        users.add(user);
    }

    //method 3: Update
    public boolean updateUsers(String id, User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    //method 4: Delete
    public boolean deleteUsers(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    //method 5: Get user by id
    public User getUserById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    //method Q12:  user buys a product directly
    public String buyProducts(String userId, String productId, String merchantId) {
        User user = getUserById(userId);
        if (user == null) {
            return "user id not found";
        }
        Product product = productService.getProductById(productId);
        if (product == null) {
            return "product id not found";
        }
        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null) {
            return "merchant id not found";
        }
        MerchantStock stock = merchantStockService.getMerchantStockById(productId, merchantId);
        if (stock == null || stock.getStock() <= 0) {
            return "product is out of stock at this merchant";
        }
        if (user.getBalance() < product.getPrice()) {
            return "balance is not enough";
        }
        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        return "success";
    }

    //extra endpoint 5: Add money to the user balance
    public String addBalance(String userId, Integer amount){
        User user = getUserById(userId);
        if(user == null){
            return "user id not found";
        }
        if(amount <= 0){
            return "amount must be more than 0";
        }
        user.setBalance(user.getBalance() + amount);
        return "success";
    }

    //extra endpoint 6: Admin gifts 100 to every customer with balance 1000 or more
    public String giftCustomers(String adminId){
        User admin = getUserById(adminId);
        if(admin == null){
            return "user id not found";
        }
        if(!admin.getRole().equals("Admin")){
            return "only admin can gift customers";
        }
        boolean gifted = false;
        for(User user : users){
            if(user.getRole().equals("Customer") && user.getBalance() >= 1000){
                user.setBalance(user.getBalance() + 100);
                gifted = true;
            }
        }
        if(!gifted){
            return "no customers to gift";
        }
        return "success";
    }

    //extra endpoint 7: Buy a product with price more than 1000 using a 10% discount code
    public String buyWithDiscount(String userId, String productId, String merchantId, String code){
        if(!code.equals("SAVE10")){
            return "invalid discount code, use SAVE10 to get 10% off";
        }
        User user = getUserById(userId);
        if(user == null){
            return "user id not found";
        }
        Product product = productService.getProductById(productId);
        if(product == null){
            return "product id not found";
        }
        if(product.getPrice() <= 1000){
            return "discount is only for products more than 1000";
        }
        if(merchantService.getMerchantById(merchantId) == null){
            return "merchant id not found";
        }
        MerchantStock stock = merchantStockService.getMerchantStockById(productId, merchantId);
        if(stock == null || stock.getStock() <= 0){
            return "product is out of stock at this merchant";
        }
        int finalPrice = product.getPrice() - (product.getPrice() * 10 / 100);
        if(user.getBalance() < finalPrice){
            return "balance is not enough";
        }
        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - finalPrice);
        return "success";
    }
}
