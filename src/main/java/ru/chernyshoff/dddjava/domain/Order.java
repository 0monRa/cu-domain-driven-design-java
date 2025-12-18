package ru.chernyshoff.dddjava.domain;

import java.util.*;

public class Order {
    private String id;
    private String guestId;
    private String waiterId;
    private List<OrderItem> items;
    private OrderStatus status;
    private double totalAmount;
    private Date createdAt;

    public Order() {
        this.id = UUID.randomUUID().toString();
        this.items = new ArrayList<>();
        this.status = OrderStatus.CREATED;
        this.createdAt = new Date();
        this.totalAmount = 0.0;
    }

    public static class OrderItem {
        private String id;
        private String menuItemId;
        private String name;
        private double price;
        private int quantity;

        public OrderItem(String menuItemId, String name, double price, int quantity) {
            this.id = UUID.randomUUID().toString();
            this.menuItemId = menuItemId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public String getId() { return id; }
        public String getMenuItemId() { return menuItemId; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    public void addItem(String menuItemId, String name, double price, int quantity) {
        OrderItem item = new OrderItem(menuItemId, name, price, quantity);
        items.add(item);
        recalculateTotal();
    }

    public void removeItem(String itemId) {
        items.removeIf(item -> item.id.equals(itemId));
        recalculateTotal();
    }

    public void updateItemQuantity(String itemId, int newQuantity) {
        for (OrderItem item : items) {
            if (item.id.equals(itemId)) {
                item.setQuantity(newQuantity);
                break;
            }
        }
        recalculateTotal();
    }

    private void recalculateTotal() {
        totalAmount = items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public void changeStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    public void assignWaiter(String waiterId) {
        this.waiterId = waiterId;
    }

    public String getId() { return id; }
    public String getGuestId() { return guestId; }
    public String getWaiterId() { return waiterId; }
    public List<OrderItem> getItems() { return new ArrayList<>(items); }
    public OrderStatus getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
    public Date getCreatedAt() { return createdAt; }

    public void setGuestId(String guestId) { this.guestId = guestId; }
    public void setWaiterId(String waiterId) { this.waiterId = waiterId; }
}
