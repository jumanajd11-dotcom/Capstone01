package com.example.Capstone01.Service;

import com.example.Capstone01.Model.Product;
import org.springframework.stereotype.Service;
import com.example.Capstone01.Model.Merchant;
import com.example.Capstone01.Model.MerchantStock;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    //Create new Array List
    ArrayList<Product> products = new ArrayList<>();

    //method 1: Get
    public ArrayList<Product> getProducts(){
        return products;
    }

    //method 2: Add
    public void addProducts(Product product){
         products.add(product);
    }

    //method 3: Update
    public Boolean updateProducts(String id ,Product product){
        for(int i=0; i < products.size(); i++){
            if(products.get(i).getId().equals(id)){
                products.set(i, product);
                return true;
            }
        }
        return false;
    }

    //method 4: Delete
    public Boolean deleteProducts(String id){
        for(int i=0; i < products.size(); i++){
            if(products.get(i).getId().equals(id)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    //method 5: Get product by id
    public Product getProductById(String id){
        for(Product product : products){
            if(product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }

    //extra endpoint 1: Find the cheapest price for every product in the basket
    public ArrayList<String> cheapestBasket(ArrayList<String> productNames){
        ArrayList<String> basket = new ArrayList<>();
        if(productNames.isEmpty()){
            return basket;
        }
        int total = 0;
        for(String productName : productNames){
            Product cheapestProduct = null;
            String merchantName = "";
            for(MerchantStock stock : merchantStockService.getMerchantStocks()){
                Product product = getProductById(stock.getProductID());
                Merchant merchant = merchantService.getMerchantById(stock.getMerchantID());
                if(product != null && merchant != null && product.getName().equalsIgnoreCase(productName) && stock.getStock() > 0){
                    if(cheapestProduct == null || product.getPrice() < cheapestProduct.getPrice()){
                        cheapestProduct = product;
                        merchantName = merchant.getName();
                    }
                }
            }
            if(cheapestProduct == null){
                basket.add(productName + ": not available");
            }else{
                basket.add(productName + ": " + cheapestProduct.getPrice() + " from " + merchantName);
                total = total + cheapestProduct.getPrice();
            }
        }
        basket.add("total: " + total);
        return basket;
    }

    //extra endpoint 2: Get products within a price range (min - max)
    public ArrayList<Product> getProductByPrice(Integer min, Integer max){
        if(min > max){
            return null;
        }
        ArrayList<Product> result = new ArrayList<>();
        for(Product product : products){
            if(product.getPrice() >= min && product.getPrice() <= max){
                result.add(product);
            }
        }
        return result;
    }

    //extra endpoint 3: Compare the same product between merchants
    public ArrayList<String> compareProduct(String name){
      ArrayList<Product> sameProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                sameProducts.add(product);
            }
        }
        sameProducts.sort(Comparator.comparing(Product::getPrice));

        ArrayList<String> result = new ArrayList<>();
        for (Product product : sameProducts) {
            for (MerchantStock stock : merchantStockService.getMerchantStocks()) {
                Merchant merchant = merchantService.getMerchantById(stock.getMerchantID());
                if (merchant != null && stock.getProductID().equals(product.getId()) && stock.getStock() > 0) {
                    result.add(product.getName() + " from " + merchant.getName() + ": " + product.getPrice());
                }
            }
        }
        return result;
    }
}
