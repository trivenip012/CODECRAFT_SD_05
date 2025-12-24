package com.codecraft.webscraper.service.impl;

import com.codecraft.webscraper.config.AppConfig;
import com.codecraft.webscraper.model.Product;
import com.codecraft.webscraper.service.ScraperService;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BookScraperService implements ScraperService {

    @Override
    public List<Product> scrapeProducts() {
        List<Product> productList = new ArrayList<>();
        String html = downloadHtml(AppConfig.TARGET_URL);

        if (html.isEmpty()) return productList;

        // We split the HTML into chunks, one for each book product
        // On this site, every book is inside <article class="product_pod">
        String[] productChunks = html.split("<article class=\"product_pod\">");

        // Skip the first chunk (header/navigation) and process the rest
        for (int i = 1; i < productChunks.length; i++) {
            String chunk = productChunks[i];
            
            String title = extractData(chunk, "title=\"(.*?)\"");
            String price = extractData(chunk, "class=\"price_color\">(.*?)<");
            String rating = extractData(chunk, "class=\"star-rating (.*?)\"");

            if (title != null && price != null) {
                productList.add(new Product(title, price, rating));
            }
        }

        return productList;
    }

    // Helper: Downloads raw HTML string from the URL
    private String downloadHtml(String urlString) {
        StringBuilder content = new StringBuilder();
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0"); // Pretend to be a browser

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            while ((line = in.readLine()) != null) {
                content.append(line);
            }
            in.close();
        } catch (Exception e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
        return content.toString();
    }

    // Helper: Uses Regex to find text between specific patterns
    private String extractData(String source, String regexPattern) {
        Pattern pattern = Pattern.compile(regexPattern);
        Matcher matcher = pattern.matcher(source);
        if (matcher.find()) {
            return matcher.group(1); // Returns the part inside the parenthesis (.*?)
        }
        return "Unknown";
    }
}