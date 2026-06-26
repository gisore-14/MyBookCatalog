package com.example.mybookcatalog;

import java.util.ArrayList;
import java.util.List;

public class WishlistManager {
    private static WishlistManager instance;
    private List<String> wishlistBookIds;

    private WishlistManager() {
        wishlistBookIds = new ArrayList<>();
    }

    public static synchronized WishlistManager getInstance() {
        if (instance == null) {
            instance = new WishlistManager();
        }
        return instance;
    }

    public void toggleWishlist(String bookId) {
        if (wishlistBookIds.contains(bookId)) {
            wishlistBookIds.remove(bookId);
        } else {
            wishlistBookIds.add(bookId);
        }
    }

    public boolean isInWishlist(String bookId) {
        return wishlistBookIds.contains(bookId);
    }

    public List<String> getWishlistBookIds() {
        return wishlistBookIds;
    }
}