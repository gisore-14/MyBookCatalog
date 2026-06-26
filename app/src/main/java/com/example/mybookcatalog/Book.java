package com.example.mybookcatalog;

import java.io.Serializable;
import java.util.List;

public class Book implements Serializable {
    private String id;
    private String title;
    private String author;
    private List<String> genres;
    private String description;
    private String coverImageUrl;
    private int coverImageResId;
    private double price;
    private int stock;
    private String isbn;
    private String sellerId;
    private String sellerName;
    private double averageRating;

    public Book(String id, String title, String author, List<String> genres, String description, 
                String coverImageUrl, double price, int stock, String isbn, 
                String sellerId, String sellerName, double averageRating) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genres = genres;
        this.description = description;
        this.coverImageUrl = coverImageUrl;
        this.coverImageResId = 0;
        this.price = price;
        this.stock = stock;
        this.isbn = isbn;
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.averageRating = averageRating;
    }

    // Constructor for local resources
    public Book(String id, String title, String author, List<String> genres, String description, 
                int coverImageResId, double price, int stock, String isbn, 
                String sellerId, String sellerName, double averageRating) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genres = genres;
        this.description = description;
        this.coverImageResId = coverImageResId;
        this.coverImageUrl = null;
        this.price = price;
        this.stock = stock;
        this.isbn = isbn;
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.averageRating = averageRating;
    }

    // Simplified constructor for existing code compatibility
    public Book(String title, String author, String priceStr, int imageResId) {
        this.title = title;
        this.author = author;
        this.coverImageResId = imageResId;
        this.genres = List.of("Fiction");
        try {
            this.price = Double.parseDouble(priceStr.replace("KSh ", "").replace(",", ""));
        } catch (Exception e) {
            this.price = 0.0;
        }
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public List<String> getGenres() { return genres; }
    public String getDescription() { return description; }
    public String getCoverImageUrl() { return coverImageUrl; }
    public int getCoverImageResId() { return coverImageResId; }
    public double getPrice() { return price; }
    public String getFormattedPrice() { return String.format("KSh %,.0f", price); }
    public int getStock() { return stock; }
    public String getIsbn() { return isbn; }
    public String getSellerId() { return sellerId; }
    public String getSellerName() { return sellerName; }
    public double getAverageRating() { return averageRating; }
}