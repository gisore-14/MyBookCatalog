package com.example.mybookcatalog;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Book implements Serializable {
    private String id;
    private String title;
    private String subtitle;
    private String author;
    private String authorBio;
    private List<String> genres;
    private String description;
    private String learningObjectives;
    private int coverImageResId;
    private String coverImageUrl;
    private double price;
    private int stock;
    private String isbn;
    private String publisher;
    private String publishDate;
    private String edition;
    private String language;
    private int pages;
    private String shelfLocation;
    private String format; // Hardcover, Paperback, eBook, PDF
    private String fileSize; // For digital books
    private String recommendedAge;
    private double averageRating;
    private int ratingCount;
    private int reviewCount;
    
    // Library specific
    private boolean isBorrowed;
    private String dueDate;
    private boolean isReserved;

    public Book(String id, String title, String subtitle, String author, String authorBio, List<String> genres, 
                String description, String learningObjectives, int coverImageResId, int stock, String isbn, 
                String publisher, String publishDate, String edition, String language, int pages, 
                String shelfLocation, String format, String fileSize, String recommendedAge, 
                double averageRating) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.author = author;
        this.authorBio = authorBio;
        this.genres = genres;
        this.description = description;
        this.learningObjectives = learningObjectives;
        this.coverImageResId = coverImageResId;
        this.stock = stock;
        this.isbn = isbn;
        this.publisher = publisher;
        this.publishDate = publishDate;
        this.edition = edition;
        this.language = language;
        this.pages = pages;
        this.shelfLocation = shelfLocation;
        this.format = format;
        this.fileSize = fileSize;
        this.recommendedAge = recommendedAge;
        this.averageRating = averageRating;
        this.ratingCount = (int) (Math.random() * 500) + 50;
        this.reviewCount = (int) (ratingCount * 0.4);
        this.isBorrowed = false;
        this.isReserved = false;
        this.price = (int) (Math.random() * 800) + 200;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public String getAuthor() { return author; }
    public String getAuthorBio() { return authorBio; }
    public List<String> getGenres() { return genres; }
    public String getDescription() { return description; }
    public String getLearningObjectives() { return learningObjectives; }
    public int getCoverImageResId() { return coverImageResId; }
    public String getCoverImageUrl() { return coverImageUrl; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getIsbn() { return isbn; }
    public String getPublisher() { return publisher; }
    public String getPublishDate() { return publishDate; }
    public String getEdition() { return edition; }
    public String getLanguage() { return language; }
    public int getPages() { return pages; }
    public String getShelfLocation() { return shelfLocation; }
    public String getFormat() { return format; }
    public String getFileSize() { return fileSize; }
    public String getRecommendedAge() { return recommendedAge; }
    public double getAverageRating() { return averageRating; }
    public int getRatingCount() { return ratingCount; }
    public int getReviewCount() { return reviewCount; }
    
    public void setPrice(double price) { this.price = price; }
    public void setCoverImageUrl(String coverImageUrl) { this.coverImageUrl = coverImageUrl; }

    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public boolean isReserved() { return isReserved; }
    public void setReserved(boolean reserved) { isReserved = reserved; }

    public String getAvailabilityStatus() {
        if (isBorrowed) return "Borrowed (Due: " + dueDate + ")";
        if (isReserved) return "Reserved";
        if (stock <= 0) return "Out of Stock";
        return "Available";
    }

    public Book(String title, String author, int imageResId) {
        this(String.valueOf(System.currentTimeMillis() + (int)(Math.random()*1000)), title, "", author, "Famous author bio...", 
             new ArrayList<>(List.of("Fiction")), "Default description...", "", imageResId, 10, "000-00000",
             "Independent Press", "2024", "1st Edition", "English", 300, "A1-B2", 
             "Paperback", "2MB", "General", 4.5);
    }
}
