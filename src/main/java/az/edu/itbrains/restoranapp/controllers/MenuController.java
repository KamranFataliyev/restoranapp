package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.models.Category;
import az.edu.itbrains.restoranapp.models.Menu;
import az.edu.itbrains.restoranapp.services.CategoryService;
import az.edu.itbrains.restoranapp.services.MenuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class MenuController {

    private final MenuService menuService;
    private final CategoryService categoryService;

    public MenuController(MenuService menuService, CategoryService categoryService) {
        this.menuService = menuService;
        this.categoryService = categoryService;
    }

    @GetMapping("/menu")
    public String showMenuPage(Model model) {
        List<Category> categories = categoryService.getAllCategories();
        Map<Long, List<Menu>> menuList = categories.stream().collect(Collectors.toMap(Category::getId, c -> menuService.findByCategoryId(c.getId())));
        model.addAttribute("categories", categories);
        model.addAttribute("menuList", menuList);
        return "menu";
    }
}
