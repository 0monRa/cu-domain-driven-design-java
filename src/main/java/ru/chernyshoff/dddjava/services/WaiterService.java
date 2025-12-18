package ru.chernyshoff.dddjava.services;
import ru.chernyshoff.dddjava.domain.Waiter;

import java.util.List;

public interface WaiterService {
    Waiter createWaiter(String name, String employeeId);

    Waiter getWaiterById(String waiterId);
    List<Waiter> getAllWaiters();
    List<Waiter> getActiveWaiters();
    Waiter getWaiterByEmployeeId(String employeeId);
    List<Waiter> getWaitersByName(String name);

    Waiter updateWaiterInfo(String waiterId, String name, String employeeId);
    Waiter updateWaiterName(String waiterId, String newName);
    Waiter updateWaiterEmployeeId(String waiterId, String newEmployeeId);
    Waiter toggleWaiterActive(String waiterId, boolean active);
    Waiter updateWaiterStats(String waiterId, double orderAmount);

    void deleteWaiter(String waiterId);
}
