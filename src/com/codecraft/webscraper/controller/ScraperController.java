package com.codecraft.webscraper.controller;

import com.codecraft.webscraper.dao.ProductDao;
import com.codecraft.webscraper.dao.impl.CsvProductDao;
import com.codecraft.webscraper.model.Product;
import com.codecraft.webscraper.service.ScraperService;
import com.codecraft.webscraper.service.impl.BookScraperService;
import com.codecraft.webscraper.view.GUI;
import java.util.List;

public class ScraperController {
    private ScraperService scraperService;
    private ProductDao productDao;

    public ScraperController() {
        this.scraperService = new BookScraperService();
        this.productDao = new CsvProductDao();
    }

    public void start() {
        GUI.display("Click OK to scrape books.toscrape.com");
        
        List<Product> products = scraperService.scrapeProducts();
        
        if (!products.isEmpty()) {
            productDao.saveProductsToCsv(products);
            GUI.display("Success! Scraped " + products.size() + " books.\nSaved to products.csv");
        } else {
            GUI.display("Failed to scrape data. Check console for errors.");
        }
    }
}