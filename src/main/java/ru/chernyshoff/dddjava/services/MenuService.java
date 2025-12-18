package ru.chernyshoff.dddjava.services;
import ru.chernyshoff.dddjava.domain.Menu;

import java.util.List;

public interface MenuService {
    Menu createMenu(String name);
    Menu.MenuItem addMenuItem(String menuId, String name, String description,
                              double price, String category);

    Menu getMenuById(String menuId);
    List<Menu> getAllMenus();
    List<Menu> getActiveMenus();
    Menu.MenuItem getMenuItemById(String menuId, String itemId);
    List<Menu.MenuItem> getAllMenuItems(String menuId);
    List<Menu.MenuItem> getAvailableMenuItems(String menuId);
    List<Menu.MenuItem> getMenuItemsByCategory(String menuId, String category);

    Menu updateMenuName(String menuId, String newName);
    Menu toggleMenuActive(String menuId, boolean active);
    Menu.MenuItem updateMenuItem(String menuId, String itemId,
                                 Menu.MenuItem updatedItem);
    Menu.MenuItem updateMenuItemPrice(String menuId, String itemId, double newPrice);
    Menu.MenuItem toggleMenuItemAvailability(String menuId, String itemId);

    void deleteMenu(String menuId);
    void deleteMenuItem(String menuId, String itemId);
}