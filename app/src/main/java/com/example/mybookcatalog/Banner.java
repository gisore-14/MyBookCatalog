package com.example.mybookcatalog;

public class Banner {
    private String title;
    private String subtitle;
    private String imageUrl;
    private int imageResId;

    public Banner(String title, String subtitle, String imageUrl) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageUrl = imageUrl;
        this.imageResId = 0;
    }

    public Banner(String title, String subtitle, int imageResId) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageResId = imageResId;
        this.imageUrl = null;
    }

    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public String getImageUrl() { return imageUrl; }
    public int getImageResId() { return imageResId; }
}