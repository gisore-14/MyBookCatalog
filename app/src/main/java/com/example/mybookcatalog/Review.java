package com.example.mybookcatalog;

public class Review {
    private String reviewId;
    private String bookId;
    private String buyerId;
    private String buyerName;
    private float rating;
    private String comment;
    private long timestamp;

    public Review(String reviewId, String bookId, String buyerId, String buyerName, float rating, String comment, long timestamp) {
        this.reviewId = reviewId;
        this.bookId = bookId;
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.rating = rating;
        this.comment = comment;
        this.timestamp = timestamp;
    }

    public String getReviewId() { return reviewId; }
    public String getBookId() { return bookId; }
    public String getBuyerId() { return buyerId; }
    public String getBuyerName() { return buyerName; }
    public float getRating() { return rating; }
    public String getComment() { return comment; }
    public long getTimestamp() { return timestamp; }
}