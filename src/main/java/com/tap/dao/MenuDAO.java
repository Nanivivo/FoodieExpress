package com.tap.dao;

import java.util.List;
import com.tap.model.Menu;

public interface MenuDAO {

    int addMenu(Menu menu);
    Menu getMenu(int menuid);
    void updateMenu(Menu menu);
    void deleteMenu(int menuid);
    List<Menu> getAllMenusByRestaurantId(int id); 
    List<Menu> getAllMenus();
}
