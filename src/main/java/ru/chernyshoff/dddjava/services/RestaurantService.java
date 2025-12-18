package ru.chernyshoff.dddjava.services;

public interface RestaurantService {
    OrderService getOrderService();

    MenuService getMenuService();

    GuestService getGuestService();

    WaiterService getWaiterService();

    void initializeSampleData();
    void clearAllData();
}
