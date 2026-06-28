package com.example.mybookcatalog;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<OrderItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addToCart(Book book, int quantity) {
        if (book == null) return;
        
        String bookId = book.getId() != null ? book.getId() : "";
        
        for (OrderItem item : cartItems) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        
        cartItems.add(new OrderItem(
                bookId, 
                book.getTitle(), 
                book.getAuthor(), 
                book.getCoverImageUrl(), 
                book.getCoverImageResId(), 
                quantity, 
                book.getPrice()
        ));
    }

    public List<OrderItem> getCartItems() {
        return cartItems;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : cartItems) {
            total += item.getPriceAtPurchase() * item.getQuantity();
        }
        return total;
    }

    public double getSelectedTotal() {
        double total = 0;
        for (OrderItem item : cartItems) {
            if (item.isSelected()) {
                total += item.getPriceAtPurchase() * item.getQuantity();
            }
        }
        return total;
    }

    public void removeItem(String bookId) {
        if (bookId == null) return;
        cartItems.removeIf(item -> item.getBookId().equals(bookId));
    }

    public void clearCart() {
        cartItems.clear();
    }
    
    public void setAllSelected(boolean selected) {
        for (OrderItem item : cartItems) {
            item.setSelected(selected);
        }
    }
}
