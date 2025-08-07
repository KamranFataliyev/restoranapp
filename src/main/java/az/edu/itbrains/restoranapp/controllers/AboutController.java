package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.models.About;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.services.AboutService;
import az.edu.itbrains.restoranapp.services.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class AboutController {
    private final AboutService aboutService;
    private final ChefService chefService;

    public AboutController(AboutService aboutService, ChefService chefService) {
        this.aboutService = aboutService;
        this.chefService = chefService;
    }

    @GetMapping("/about")
    public String showAboutPage(Model model) {
        List<About> aboutInfo = aboutService.getAllAboutInfo();

        if (!aboutInfo.isEmpty()) {
            About about = aboutInfo.get(0);
            List<String> imageList = Arrays.asList(about.getImages().split(","));
            model.addAttribute("imageList", imageList);
        }

        model.addAttribute("about", aboutInfo);

        List<Chef> chefs = chefService.getAllChefs();
        model.addAttribute("chefs", chefs);

        return "about";
    }

}
