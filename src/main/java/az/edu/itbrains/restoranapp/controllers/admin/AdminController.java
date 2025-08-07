package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.services.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {


    private final ServiceService serviceService;
    private final MenuService menuService;
    private final ReservationService reservationService;
    private final AboutService aboutService;
    private final ChefService chefService;
    private final TestimonialService testimonialService;
    private final ContactService contactService;

    public AdminController(ServiceService serviceService, MenuService menuService, ReservationService reservationService, AboutService aboutService, ChefService chefService, TestimonialService testimonialService, ContactService contactService) {
        this.serviceService = serviceService;
        this.menuService = menuService;
        this.reservationService = reservationService;
        this.aboutService = aboutService;
        this.chefService = chefService;
        this.testimonialService = testimonialService;
        this.contactService = contactService;
    }

    @GetMapping("/admin")
    public String home(Model model){

        model.addAttribute("serviceCount", serviceService.count());
        model.addAttribute("menuCount", menuService.count());
        model.addAttribute("reservationCount", reservationService.count());
        model.addAttribute("aboutCount", aboutService.count());
        model.addAttribute("chefCount", chefService.count());
        model.addAttribute("testimonialCount", testimonialService.count());
        model.addAttribute("contactCount", contactService.count());

        return "/admin/index.html";
    }


}
