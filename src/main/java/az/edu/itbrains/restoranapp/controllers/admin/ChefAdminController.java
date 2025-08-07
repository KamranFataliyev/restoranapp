package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefCreateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuUpdateDto;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.services.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ChefAdminController {

    private final ChefService chefService;

    public ChefAdminController(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping("/admin/team")
    public String index(Model model) {
        List<ChefAdminDto> chefAdminDtoList = chefService.getAdminChef();
        model.addAttribute("chefs", chefAdminDtoList);
        return "/admin/team/index";
    }

    @GetMapping("/admin/team/create")
    public String create() {
        return "/admin/team/create";
    }

    @PostMapping("/admin/team/create")
    public String create(ChefCreateDto chefCreateDto) {
        chefService.createChef(chefCreateDto);
        return "redirect:/admin/team";
    }


    @GetMapping("/admin/team/edit/{id}")
    public String update(@PathVariable Long id ,  Model model) {
        ChefUpdateDto chefUpdateDto = chefService.getUpdateChef(id);
        model.addAttribute("chefs", chefUpdateDto);
        return "admin/team/update";
    }

    @PostMapping("admin/team/edit/{id}")
    public String update(@PathVariable Long id, ChefUpdateDto chefUpdateDto) {
        ChefUpdateDto chef = chefService.updateChef(id,chefUpdateDto);
        return "redirect:/admin/team";
    }

    @GetMapping("/admin/team/remove/{id}")
    public String deleteTeam(@PathVariable Long id)
    {
        return "admin/team/remove";
    }

    @PostMapping("/admin/team/remove/{id}")
    public String removeTeam(@PathVariable Long id)
    {
        chefService.removeTeam(id);
        return "redirect:/admin/team";
    }
}