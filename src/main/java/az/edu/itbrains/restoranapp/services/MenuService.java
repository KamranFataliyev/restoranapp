package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.menu.MenuAdminDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuCreateDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuUpdateDto;
import az.edu.itbrains.restoranapp.models.Menu;

import java.util.List;


public interface MenuService {
    List<Menu> getAllMenus();

    List<Menu> findByCategoryId(Long categoryId);

    List<MenuAdminDto> getAdminMenus();

    boolean createMenu(MenuCreateDto menuCreateDto);

    MenuUpdateDto getUpdateMenu(Long id);

    MenuUpdateDto updateMenu(Long id , MenuUpdateDto menuUpdateDto);

    void removeMenu(Long id);

    long count();
}
