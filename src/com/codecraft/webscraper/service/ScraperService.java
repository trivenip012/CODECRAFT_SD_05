package com.codecraft.webscraper.service;
import com.codecraft.webscraper.model.Product;
import java.util.List;

public interface ScraperService {
    List<Product> scrapeProducts();
}