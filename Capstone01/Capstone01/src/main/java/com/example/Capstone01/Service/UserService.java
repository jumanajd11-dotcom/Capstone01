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

    //Array List for discount
    public ArrayList<String> discountCodes = new ArrayList<>(List.of("SAVE10", "WELCOME10", "EID10"));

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
            return 1;
        }
        Product product = productService.getProductById(productId);
        if (product == null) {
            return 2;
        }
        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null) {
            return 3;
        }
        MerchantStock stock = merchantStockService.getMerchantStockById(productId, merchantId);
        if (stock == null ) {
            return 4;
        }
        if(stock.getStock() <= 0){
            return 5;
        }
        if (user.getBalance() < product.getPrice()) {
            return 6;
        }
        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        return 0;
    }

    //extra endpoint 4: Add money to the user balance
    public String addBalance(String userId, Integer amount){
         User user = getUserById(userId);
        if(user == null){
            return 1;
        }
        if(amount <= 0){
            return 2;
        }
        if(amount >= 1000){
            user.setBalance(user.getBalance() + amount + 100);
            return 3;
        }
        user.setBalance(user.getBalance() + amount);
        return 0;
    }

    //extra endpoint 5: Buy a product with price more than 1000 using a 10% discount code
    public String buyWithDiscount(String userId, String productId, String merchantId, String code){
        User user = getUserById(userId);
        if (user == null) {
            return 0;
        }
        Product product = productService.getProductById(productId);
        if (product == null) {
            return 1;
        }
        if (merchantService.getMerchantById(merchantId) == null) {
            return 2;
        }
        MerchantStock stock = merchantStockService.getMerchantStockById(productId, merchantId);
        if (stock == null || stock.getStock() <= 0) {
            return 3;
        }
        if (!discountCodes.contains(code)) {
            return 4;
        }
        if (product.getPrice() <= 1000) {
            return 5;
        }
        int finalPrice = product.getPrice() - (product.getPrice() * 10 / 100);
        if (user.getBalance() < finalPrice) {
            return 6;
        }
        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - finalPrice);
        return 7;
    }
}
