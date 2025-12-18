package ru.chernyshoff.dddjava.domain;

public enum OrderStatus {
    CREATED("Создан"),
    IN_PROGRESS("В обработке"),
    READY("Готов"),
    PAID("Оплачен"),
    CANCELLED("Отменен");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
