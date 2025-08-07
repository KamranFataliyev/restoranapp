package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.dtos.about.AboutAdminDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutCreateDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutUpdateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefCreateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.services.AboutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AboutAdminController {
    private final AboutService aboutService;

    public AboutAdminController(AboutService aboutService) {
        this.aboutService = aboutService;
    }

    @GetMapping("/admin/about")
    public String index(Model model) {
        List<AboutAdminDto> aboutAdminDtoList = aboutService.getAdminAbout();
        model.addAttribute("abouts", aboutAdminDtoList);
        return "/admin/about/index";
    }

    @GetMapping("/admin/about/create")
    public String create() {
        return "/admin/about/create";
    }

    @PostMapping("/admin/about/create")
    public String create(AboutCreateDto aboutCreateDto) {
        aboutService.createAbout(aboutCreateDto);
        return "redirect:/admin/about";
    }

    @GetMapping("/admin/about/edit/{id}")
    public String update(@PathVariable Long id , Model model) {
        AboutUpdateDto aboutUpdateDto = aboutService.getUpdateAbout(id);
        model.addAttribute("abouts", aboutUpdateDto);
        return "admin/about/update";
    }

    @PostMapping("admin/about/edit/{id}")
    public String update(@PathVariable Long id, AboutUpdateDto aboutUpdateDto) {
        AboutUpdateDto about = aboutService.updateAbout(id,aboutUpdateDto);
        return "redirect:/admin/about";
    }

    @GetMapping("/admin/about/remove/{id}")
    public String deleteAbout(@PathVariable Long id)
    {
        return "admin/about/remove";
    }

    @PostMapping("/admin/about/remove/{id}")
    public String removeAbout(@PathVariable Long id)
    {
        aboutService.removeAbout(id);
        return "redirect:/admin/about";
    }
}
