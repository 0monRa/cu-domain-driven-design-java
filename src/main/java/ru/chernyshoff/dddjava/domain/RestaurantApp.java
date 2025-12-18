package ru.chernyshoff.dddjava.domain;

public class RestaurantApp {
    public static void main(String[] args) {
        // Инициализация репозиториев
        Order.Repository orderRepository = new Order.Repository();
        Menu.Repository menuRepository = new Menu.Repository();
        Guest.Repository guestRepository = new Guest.Repository();
        Waiter.Repository waiterRepository = new Waiter.Repository();

        // Инициализация сервисов
        Order.Service orderService = new Order.Service(orderRepository, menuRepository,
                guestRepository, waiterRepository);
        Menu.Service menuService = new Menu.Service(menuRepository);

        // Создание меню
        Menu menu = menuService.createMenu("Основное меню");

        // Добавление позиций в меню
        menuService.addMenuItemToMenu(menu.getId(), "Пицца Маргарита",
                "Классическая пицца", 550.0, "Пицца");
        menuService.addMenuItemToMenu(menu.getId(), "Салат Цезарь",
                "Салат с курицей", 350.0, "Салат");
        menuService.addMenuItemToMenu(menu.getId(), "Кофе Латте",
                "Ароматный кофе", 200.0, "Напитки");

        // Создание гостя
        Guest guest = new Guest("Иван Иванов", "+79123456789");
        guestRepository.save(guest);

        // Создание официанта
        Waiter waiter = new Waiter("Петр Петров", "W001");
        waiterRepository.save(waiter);

        // Создание заказа
        Order order = orderService.createOrder(guest.getId(), waiter.getId());
        System.out.println("Создан заказ #" + order.getId());

        // Добавление позиций в заказ
        Menu.MenuItem pizzaItem = menu.findItemById(menu.getItems().get(0).getId());
        Menu.MenuItem saladItem = menu.findItemById(menu.getItems().get(1).getId());

        orderService.addMenuItemToOrder(order.getId(), menu.getId(),
                pizzaItem.getId(), 2);
        orderService.addMenuItemToOrder(order.getId(), menu.getId(),
                saladItem.getId(), 1);

        // Вывод информации о заказе
        System.out.println("Сумма заказа: " + orderService.getOrderTotal(order.getId()));

        // Завершение заказа
        orderService.completeOrder(order.getId());
        System.out.println("Заказ завершен");

        // Статистика
        System.out.println("Гость посетил ресторан: " + guest.getVisitCount() + " раз");
        System.out.println("Официант обслужил столов: " + waiter.getTablesServed());
        System.out.println("Выручка официанта: " + waiter.getTotalSales());

        // Пример получения всех активных заказов
        System.out.println("\nАктивные заказы:");
        for (Order o : orderRepository.findByStatus(OrderStatus.PAID)) {
            System.out.println("Заказ #" + o.getId() + " на сумму " + o.getTotalAmount());
        }
    }
}
