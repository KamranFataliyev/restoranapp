
package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.models.*;

import az.edu.itbrains.restoranapp.services.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    private final ServiceService serviceService;
    private final AboutService aboutService;
    private final CategoryService categoryService;
    private final MenuService menuService;
    private final ChefService chefService;

    public HomeController(ServiceService serviceService, AboutService aboutService, CategoryService categoryService, MenuService menuService, ChefService chefService) {
        this.serviceService = serviceService;
        this.aboutService = aboutService;
        this.categoryService = categoryService;
        this.menuService = menuService;
        this.chefService = chefService;
    }

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("hello","Ləzzətli yeməyimizdən həzz al");
        List<Services> servicesList = serviceService.getAllServices();
        model.addAttribute("services", servicesList);
        List<About> aboutInfo = aboutService.getAllAboutInfo();

        if (!aboutInfo.isEmpty()) {
            About about = aboutInfo.get(0);
            List<String> imageList = Arrays.asList(about.getImages().split(","));
            model.addAttribute("imageList", imageList);
        }

        model.addAttribute("about", aboutInfo);

        List<Category> categories = categoryService.getAllCategories();
        Map<Long, List<Menu>> menuList = categories.stream().collect(Collectors.toMap(Category::getId, c -> menuService.findByCategoryId(c.getId())));
        model.addAttribute("categories", categories);
        model.addAttribute("menuList", menuList);

        List<Chef> chefs = chefService.getAllChefs();
        model.addAttribute("chefs", chefs);

        return "index.html";
    }





}