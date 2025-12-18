package ru.chernyshoff.dddjava.domain;

public class Waiter {
    private String id;
    private String name;
    private String employeeId;
    private boolean active;
    private int tablesServed;
    private double totalSales;

    public Waiter(String name, String employeeId) {
        this.id = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.employeeId = employeeId;
        this.active = true;
        this.tablesServed = 0;
        this.totalSales = 0.0;
    }

    public void serveTable(double orderAmount) {
        this.tablesServed++;
        this.totalSales += orderAmount;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public double getAverageSale() {
        return tablesServed > 0 ? totalSales / tablesServed : 0.0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmployeeId() { return employeeId; }
    public boolean isActive() { return active; }
    public int getTablesServed() { return tablesServed; }
    public double getTotalSales() { return totalSales; }

    public void setName(String name) { this.name = name; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
}
