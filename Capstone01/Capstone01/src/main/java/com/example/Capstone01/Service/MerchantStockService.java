package com.example.Capstone01.Service;

import com.example.Capstone01.Model.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantStockService {

    //Create new Array List
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    //method 1: Get
    public ArrayList<MerchantStock> getMerchantStocks(){
        return merchantStocks;
    }

    //method 2: Add
    public void addMerchantStocks(MerchantStock merchantStock){
        merchantStocks.add(merchantStock);
    }

    //method 3: Update
    public boolean updateMerchantStocks(String id, MerchantStock merchantStock){
        for(int i=0; i< merchantStocks.size(); i++){
            if(merchantStocks.get(i).getId().equals(id)){
                merchantStocks.set(i,merchantStock);
                return true;
            }
        }
        return false;
    }

    //method 4: Delete
    public boolean deleteMerchantStocks(String id){
        for(int i=0; i< merchantStocks.size(); i++){
            if(merchantStocks.get(i).getId().equals(id)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    //method Q11: merchant can add more stocks of product to a merchant Stock
    public String addStock(String productId, String merchantId, Integer amount){
            if(amount <= 0){
            return 1;
        }
        boolean productFound = false;
        for(MerchantStock merchantStock : merchantStocks){
            if(merchantStock.getProductID().equals(productId)){
                productFound = true;
                if(merchantStock.getMerchantID().equals(merchantId)){
                    merchantStock.setStock(merchantStock.getStock() + amount);
                    return 0;
                }
            }
        }
        if(!productFound){
            return 2;
        }
        return 3;
    }

    //method 6: Get merchant stock by id
    public MerchantStock getMerchantStockById(String productId, String merchantId){
        for(MerchantStock merchantStock : merchantStocks){
            if(merchantStock.getProductID().equals(productId) && merchantStock.getMerchantID().equals(merchantId)){
                return merchantStock;
            }
        }
        return null;
    }
}
