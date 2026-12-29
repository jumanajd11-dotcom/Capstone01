package com.example.Capstone01.Service;

import com.example.Capstone01.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    //Create new Array List
    ArrayList<Merchant> merchants = new ArrayList<>();

    //method 1: Get
    public ArrayList<Merchant> getMerchants(){
        return merchants;
    }

    //method 2: Add
    public void addMerchants(Merchant merchant){
         merchants.add(merchant);
    }

    //method 3: Update
    public Boolean updateMerchants(String id, Merchant merchant){
        for(int i =0 ; i< merchants.size(); i ++ ){
            if(merchants.get(i).getId().equals(id)){
                merchants.set(i,merchant);
                return true;
            }
        }
        return false;
    }

    //method 4: Delete
    public Boolean deleteMerchants(String id){
        for(int i=0; i < merchants.size(); i++){
            if(merchants.get(i).getId().equals(id)){
                merchants.remove(i);
                return true;
            }
        }
        return false;
    }

    //method 5: Get merchant by id
    public Merchant getMerchantById(String id){
        for(Merchant merchant : merchants){
            if(merchant.getId().equals(id)){
                return merchant;
            }
        }
        return null;
    }
}
