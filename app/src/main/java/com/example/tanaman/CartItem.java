package com.example.tanaman;

public class CartItem {

    private int id;
    private String name;
    private String type;
    private double price;
    private int quantity;
    private int imageResId;
    private boolean isSelected;

    // Constructor
    public CartItem(int id, String name, String type, double price, int quantity, int imageResId, boolean isSelected) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.imageResId = imageResId;
        this.isSelected = isSelected;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public int getImageResId() { return imageResId; }
    public boolean isSelected() { return isSelected; }

    // Setters
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setSelected(boolean selected) { isSelected = selected; }
}
