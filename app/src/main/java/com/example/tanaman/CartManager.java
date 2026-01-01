package com.example.tanaman;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    // 1. Static instance for the Singleton pattern
    private static CartManager instance;

    // 2. List to hold the items in the cart
    private final List<CartItem> cartItems = new ArrayList<>();

    // 3. Private constructor to prevent direct instantiation
    private CartManager() {
    }

    // 4. Public method to get the single instance of the class
    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    // 5. Method to add an item to the cart
    public void addItem(CartItem item) {
        // Optional: Check if the item already exists and update quantity instead
        for (CartItem existingItem : cartItems) {
            if (existingItem.getId() == item.getId()) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                return; // Exit after updating
            }
        }
        // If the item is not in the cart, add it as a new entry
        cartItems.add(item);
    }

    // 6. Method to get all items in the cart
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    // (Optional) Add other methods as needed, e.g., to remove items or clear the cart
    public void removeItem(CartItem item) {
        cartItems.remove(item);
    }

    public void clearCart() {
        cartItems.clear();
    }
}
