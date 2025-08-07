package az.edu.itbrains.restoranapp.controllers.admin;


import az.edu.itbrains.restoranapp.dtos.menu.MenuAdminDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuCreateDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuUpdateDto;
import az.edu.itbrains.restoranapp.services.MenuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MenuAdminController {

    private final MenuService menuService;

    public MenuAdminController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/admin/menu")
    public String index(Model model){
        List<MenuAdminDto> menuAdminDtoList = menuService.getAdminMenus();
        model.addAttribute("menus" , menuAdminDtoList);
        return "/admin/menu/index.html";
    }

    @GetMapping("admin/menu/create")
    public String create(){
        return "admin/menu/create";
    }

    @PostMapping("admin/menu/create")
    public String create(MenuCreateDto menuCreateDto){
        boolean createMenu = menuService.createMenu(menuCreateDto);
        return "redirect:/admin/menu";
    }

    @GetMapping("admin/menu/edit/{id}")
    public String update(@PathVariable Long id, Model model) {
        MenuUpdateDto menuUpdateDto = menuService.getUpdateMenu(id);
        model.addAttribute("menus", menuUpdateDto);
        return "admin/menu/update";
    }

    @PostMapping("admin/menu/edit/{id}")
    public String update(@PathVariable Long id, MenuUpdateDto menuUpdateDto) {
        MenuUpdateDto menu = menuService.updateMenu(id,menuUpdateDto);
        return "redirect:/admin/menu";
    }

    @GetMapping("/admin/menu/remove/{id}")
    public String deleteMenu(@PathVariable Long id)
    {
        return "admin/menu/remove";
    }

    @PostMapping("/admin/menu/remove/{id}")
    public String removeMenu(@PathVariable Long id)
    {
        menuService.removeMenu(id);
        return "redirect:/admin/menu";
    }





}
