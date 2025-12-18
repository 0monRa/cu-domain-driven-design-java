package ru.chernyshoff.dddjava.services;

import ru.chernyshoff.dddjava.domain.Order;
import ru.chernyshoff.dddjava.domain.OrderStatus;

import java.util.List;

public interface OrderService {
    Order createOrder(String guestId, String waiterId);

    Order getOrderById(String orderId);
    List<Order> getAllOrders();
    List<Order> getOrdersByGuestId(String guestId);
    List<Order> getOrdersByWaiterId(String waiterId);
    List<Order> getOrdersByStatus(OrderStatus status);

    Order updateOrderStatus(String orderId, OrderStatus newStatus);
    Order updateOrderWaiter(String orderId, String waiterId);
    Order addItemToOrder(String orderId, Order.OrderItem item);
    Order updateOrderItem(String orderId, String itemId, int newQuantity);
    Order removeItemFromOrder(String orderId, String itemId);

    void deleteOrder(String orderId);
}
