package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.services.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ChefController {

    private final ChefService chefService;

    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping("/team")
    public String showTeamPage(Model model) {
        List<Chef> chefs = chefService.getAllChefs();
        model.addAttribute("chefs", chefs);
        return "team";
    }
}
