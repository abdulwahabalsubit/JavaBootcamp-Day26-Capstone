package org.example.javabootcampday26capstone.Service;

import lombok.AllArgsConstructor;
import org.example.javabootcampday26capstone.Model.Category;
import org.example.javabootcampday26capstone.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@AllArgsConstructor
public class ProductService {
    private final CategoryService categoryService;
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts() {
        return products;
    }

    public boolean addProduct(Product product) {
        for (Category category : categoryService.getCategories()) {
            if (category.getId().equalsIgnoreCase(product.getCategoryId())) {
                products.add(product);
                return true;
            }
        }
        return false;
    }

    public String updateProduct(String id, Product product) {

        boolean productExists = false;
        for (Category category : categoryService.getCategories()) {
            if (category.getId().equalsIgnoreCase(product.getCategoryId())) {
                productExists = true;
                break;
            }
        }
        if (!productExists) {
            return "category not found";
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equalsIgnoreCase(id)) {
                product.setId(products.get(i).getId());
                products.set(i, product);
                return "updated";
            }
        }
        return "product not found";
    }

    public boolean deleteProduct(String id) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                products.remove(product);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Product> getProductsByCategory(String categoryId) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategoryId().equalsIgnoreCase(categoryId)) {
                result.add(product);
            }
        }
        return result;
    }

    public ArrayList<Product> getProductsByMaxPrice(double maxPrice) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }
        return result;
    }

}