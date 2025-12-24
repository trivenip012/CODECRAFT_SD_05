package com.codecraft.webscraper.dao.impl;

import com.codecraft.webscraper.config.AppConfig;
import com.codecraft.webscraper.dao.ProductDao;
import com.codecraft.webscraper.model.Product;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class CsvProductDao implements ProductDao {
    @Override
    public void saveProductsToCsv(List<Product> products) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(AppConfig.CSV_FILE_PATH))) {
            writer.println("Name,Price,Rating"); // Header
            for (Product p : products) {
                // Remove commas from name to prevent CSV errors
                String cleanName = p.getName().replace(",", " "); 
                writer.println(cleanName + "," + p.getPrice() + "," + p.getRating());
            }
            System.out.println("Saved " + products.size() + " items to CSV.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}