package com.example.Capstone01.Service;

import com.example.Capstone01.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    //Create new Array List
    ArrayList<Category> categories = new ArrayList<>();

    //method 1: Get
    public ArrayList<Category> getCategory() {
        return categories;
    }

    //method 2: Add
    public void addCategory(Category category) {
        categories.add(category);
    }

    //method 3: Update
    public Boolean updateCategory(String id, Category category) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getId().equals(id)) {
                categories.set(i, category);
                return true;
            }
        }
        return false;
    }

    //method 4: Delete
    public Boolean deleteCategory(String id) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getId().equals(id)) {
                categories.remove(i);
                return true;
            }
        }
        return false;
    }
}
