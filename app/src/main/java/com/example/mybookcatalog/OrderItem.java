package com.example.mybookcatalog;

public class OrderItem {
    private String bookId;
    private String bookTitle;
    private String bookAuthor;
    private String imageUrl;
    private int imageResId;
    private int quantity;
    private double priceAtPurchase;
    private boolean selected = true;

    public OrderItem(String bookId, String bookTitle, String bookAuthor, 
                     String imageUrl, int imageResId, int quantity, double priceAtPurchase) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.imageUrl = imageUrl;
        this.imageResId = imageResId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public String getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getBookAuthor() { return bookAuthor; }
    public String getImageUrl() { return imageUrl; }
    public int getImageResId() { return imageResId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPriceAtPurchase() { return priceAtPurchase; }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    
    public String getFormattedPrice() {
        return String.format("KSh %,.0f.00", priceAtPurchase * quantity);
    }
}
