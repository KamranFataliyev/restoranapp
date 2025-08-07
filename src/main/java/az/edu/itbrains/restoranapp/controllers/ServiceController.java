package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.models.Services;
import az.edu.itbrains.restoranapp.services.ServiceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ServiceController {
    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping("/service")
    public String showServicesPage(Model model) {
        List<Services> servicesList = serviceService.getAllServices();
        model.addAttribute("services", servicesList);
        return "service";
    }
}
