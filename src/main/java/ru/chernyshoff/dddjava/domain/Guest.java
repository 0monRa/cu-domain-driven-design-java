package ru.chernyshoff.dddjava.domain;

public class Guest {
    private String id;
    private String name;
    private String phone;
    private String email;
    private int visitCount;

    public Guest(String name, String phone) {
        this.id = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.phone = phone;
        this.visitCount = 0;
    }

    public void incrementVisitCount() {
        this.visitCount++;
    }

    public void updateContactInfo(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    // Геттеры
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public int getVisitCount() { return visitCount; }

    // Сеттеры
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
}
