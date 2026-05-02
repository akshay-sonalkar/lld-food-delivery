package com.lld.fooddelivery.model;

import java.util.*;
import java.util.stream.Collectors;

public class Restaurant {
    private final String restaurantId;
    private final String name;
    private final String cuisine;
    private final Map<String, MenuItem> menu = new LinkedHashMap<>();

    public Restaurant(String restaurantId, String name, String cuisine) {
        this.restaurantId=restaurantId; this.name=name; this.cuisine=cuisine;
    }

    public void addMenuItem(MenuItem item) { menu.put(item.getItemId(), item); }

    public Optional<MenuItem> getItem(String itemId) { return Optional.ofNullable(menu.get(itemId)); }

    public List<MenuItem> getAvailableMenu() {
        return menu.values().stream().filter(MenuItem::isAvailable).collect(Collectors.toList());
    }

    public String getRestaurantId() { return restaurantId; }
    public String getName() { return name; }

    @Override public String toString() { return "Restaurant[" + restaurantId + "] " + name + " (" + cuisine + ")"; }
}
