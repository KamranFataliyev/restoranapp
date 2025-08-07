package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuCreateDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceAdminDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceCreateDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceUpdateDto;
import az.edu.itbrains.restoranapp.services.ServiceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ServiceAdminController {

    private final ServiceService serviceService;

    public ServiceAdminController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping("/admin/service")
    public String index(Model model) {
        List<ServiceAdminDto> serviceAdminDtoList = serviceService.getAdminServices();
        model.addAttribute("services", serviceAdminDtoList);
        return "/admin/service/index.html";
    }

    @GetMapping("admin/service/create")
    public String create(){
        return "admin/service/create";
    }

    @PostMapping("admin/service/create")
    public String create(ServiceCreateDto serviceCreateDto){
        serviceService.createService(serviceCreateDto);
        return "redirect:/admin/service";
    }

    @GetMapping("/admin/service/edit/{id}")
    public String update(@PathVariable Long id , Model model) {
        ServiceUpdateDto serviceUpdateDto = serviceService.getUpdateService(id);
        model.addAttribute("services", serviceUpdateDto);
        return "admin/service/update";
    }

    @PostMapping("admin/service/edit/{id}")
    public String update(@PathVariable Long id, ServiceUpdateDto serviceUpdateDto) {
        ServiceUpdateDto service = serviceService.updateChef(id,serviceUpdateDto);
        return "redirect:/admin/service";
    }

    @GetMapping("/admin/service/remove/{id}")
    public String deleteService(@PathVariable Long id)
    {
        return "admin/service/remove";
    }

    @PostMapping("/admin/service/remove/{id}")
    public String removeService(@PathVariable Long id)
    {
        serviceService.removeService(id);
        return "redirect:/admin/service";
    }
}
