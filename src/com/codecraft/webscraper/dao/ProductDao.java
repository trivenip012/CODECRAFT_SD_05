package com.codecraft.webscraper.dao;
import com.codecraft.webscraper.model.Product;
import java.util.List;

public interface ProductDao {
    void saveProductsToCsv(List<Product> products);
}