package com.lld.fooddelivery.model;

public class MenuItem {
    private final String itemId;
    private final String name;
    private final double price;
    private boolean available;

    public MenuItem(String itemId, String name, double price) {
        this.itemId=itemId; this.name=name; this.price=price; this.available=true;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean a) { this.available = a; }

    @Override public String toString() { return name + " Rs" + price; }
}
