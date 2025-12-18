package ru.chernyshoff.dddjava.domain;
import java.util.*;

public class Menu {
    private String id;
    private String name;
    private List<MenuItem> items;
    private boolean active;

    public Menu(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.items = new ArrayList<>();
        this.active = true;
    }

    public static class MenuItem {
        private String id;
        private String name;
        private String description;
        private double price;
        private boolean available;
        private String category;

        public MenuItem(String name, String description, double price, String category) {
            this.id = UUID.randomUUID().toString();
            this.name = name;
            this.description = description;
            this.price = price;
            this.category = category;
            this.available = true;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public double getPrice() { return price; }
        public boolean isAvailable() { return available; }
        public String getCategory() { return category; }

        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setPrice(double price) { this.price = price; }
        public void setAvailable(boolean available) { this.available = available; }
        public void setCategory(String category) { this.category = category; }
    }

    public void addItem(String name, String description, double price, String category) {
        MenuItem item = new MenuItem(name, description, price, category);
        items.add(item);
    }

    public void removeItem(String itemId) {
        items.removeIf(item -> item.id.equals(itemId));
    }

    public MenuItem findItemById(String itemId) {
        return items.stream()
                .filter(item -> item.id.equals(itemId))
                .findFirst()
                .orElse(null);
    }

    public List<MenuItem> getAvailableItems() {
        List<MenuItem> availableItems = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }
        return availableItems;
    }

    public List<MenuItem> getItemsByCategory(String category) {
        List<MenuItem> categoryItems = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.getCategory().equals(category)) {
                categoryItems.add(item);
            }
        }
        return categoryItems;
    }

    public void updateItemPrice(String itemId, double newPrice) {
        MenuItem item = findItemById(itemId);
        if (item != null) {
            item.setPrice(newPrice);
        }
    }

    public void toggleItemAvailability(String itemId) {
        MenuItem item = findItemById(itemId);
        if (item != null) {
            item.setAvailable(!item.isAvailable());
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<MenuItem> getItems() { return new ArrayList<>(items); }
    public boolean isActive() { return active; }

    public void setName(String name) { this.name = name; }
    public void setActive(boolean active) { this.active = active; }
}
