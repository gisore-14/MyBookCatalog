package com.example.mybookcatalog;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
        for (OrderItem item : cartItems) {
            if (item.getBookId().equals(book.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new OrderItem(
                book.getId(), 
                book.getTitle(), 
                book.getAuthor(), 
                book.getSellerName(), 
                book.getCoverImageUrl(), 
                book.getCoverImageResId(), 
                quantity, 
                book.getPrice()
        ));
    }

    public List<OrderItem> getCartItems() {
        return cartItems;
    }

    public Map<String, List<OrderItem>> getGroupedCartItems() {
        Map<String, List<OrderItem>> grouped = new LinkedHashMap<>();
        for (OrderItem item : cartItems) {
            String seller = item.getSellerName() != null ? item.getSellerName() : "Other Sellers";
            if (!grouped.containsKey(seller)) {
                grouped.put(seller, new ArrayList<>());
            }
            grouped.get(seller).add(item);
        }
        return grouped;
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

    public void setSellerSelected(String sellerName, boolean selected) {
        for (OrderItem item : cartItems) {
            if (item.getSellerName().equals(sellerName)) {
                item.setSelected(selected);
            }
        }
    }
}
