package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.menu.MenuAdminDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuCreateDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuUpdateDto;
import az.edu.itbrains.restoranapp.models.Menu;
import az.edu.itbrains.restoranapp.repositories.MenuRepository;
import az.edu.itbrains.restoranapp.services.MenuService;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;

    public MenuServiceImpl(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    @Override
    public List<Menu> getAllMenus() {
        return menuRepository.findAll();
    }

    @Override
    public List<Menu> findByCategoryId(Long categoryId) {
        return menuRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<MenuAdminDto> getAdminMenus() {
        List<Menu> getAllMenus = menuRepository.findAll();
        List<MenuAdminDto> menuAdminDtoList = new ArrayList<>();

        for (Menu menu : getAllMenus) {
            if (menu.getName() == null || menu.getDescription() == null) {
                continue;
            }


            MenuAdminDto menuAdminDto = new MenuAdminDto();
            menuAdminDto.setId(menu.getId());
            menuAdminDto.setName(menu.getName());
            menuAdminDto.setPrice(menu.getPrice());
            menuAdminDto.setImageUrl(menu.getImageUrl());
            menuAdminDto.setDescription(menu.getDescription());
            menuAdminDtoList.add(menuAdminDto);
        }
        return menuAdminDtoList;
    }


    @Override
    public boolean createMenu(MenuCreateDto menuCreateDto) {
        if (menuCreateDto.getName() == null) {
            return false;
        }

        Menu findMenu = menuRepository.findByNameAndPriceAndDescriptionAndImageUrl(
                menuCreateDto.getName(),
                menuCreateDto.getPrice(),
                menuCreateDto.getDescription(),
                menuCreateDto.getImageUrl()
        );

        if (findMenu != null) {
            return false; // Əgər artıq varsa, yaratmırıq
        }

        Menu menu = new Menu();
        menu.setName(menuCreateDto.getName());
        menu.setPrice(menuCreateDto.getPrice());
        menu.setDescription(menuCreateDto.getDescription());
        menu.setImageUrl(menuCreateDto.getImageUrl());
        menu.setCategory(menuCreateDto.getCategory());
        menuRepository.save(menu);
        return true;
    }


    @Override
    public MenuUpdateDto getUpdateMenu(Long id) {
        Menu findMenu = menuRepository.findById(id).orElseThrow();
        MenuUpdateDto menuUpdateDto = new MenuUpdateDto(findMenu.getName(), findMenu.getDescription(), findMenu.getPrice(),findMenu.getImageUrl(), findMenu.getCategory());
        return menuUpdateDto;
    }

    @Override
    public MenuUpdateDto updateMenu(Long id, MenuUpdateDto menuUpdateDto) {
        Menu findMenu = menuRepository.findById(id).orElseThrow();
        findMenu.setName(menuUpdateDto.getName());
        findMenu.setPrice(menuUpdateDto.getPrice());
        findMenu.setDescription(menuUpdateDto.getDescription());
        findMenu.setImageUrl(menuUpdateDto.getImageUrl());
        findMenu.setCategory(menuUpdateDto.getCategory());
        menuRepository.save(findMenu);
        return menuUpdateDto;
    }

    @Override
    public void removeMenu(Long id) {
        Menu menu = menuRepository.findById(id).orElseThrow();
        menuRepository.delete(menu);
    }

    @Override
    public long count() {
        return menuRepository.count();
    }
}
