package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;
import az.edu.itbrains.restoranapp.dtos.reservation.ReservationSendDto;
import az.edu.itbrains.restoranapp.services.ContactService;
import az.edu.itbrains.restoranapp.services.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ReservationAdminController {
    private final ReservationService reservationService;


    public ReservationAdminController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }


    @GetMapping("/admin/booking")
    public String index(Model model) {
        List<ReservationSendDto> reservationSendDtos = reservationService.getAdminService();
        model.addAttribute("booking", reservationSendDtos);
        return "/admin/booking/index";
    }


    @GetMapping("/admin/booking/view/{id}")
    public String view(@PathVariable Long id , Model model) {
        ReservationSendDto reservationSendDto = reservationService.getViewReservation(id);
        model.addAttribute("booking", reservationSendDto);
        return "admin/booking/view";
    }

    @GetMapping("/admin/booking/remove/{id}")
    public String deleteReservation(@PathVariable Long id)
    {
        return "admin/booking/remove";
    }

    @PostMapping("/admin/booking/remove/{id}")
    public String removeReservation(@PathVariable Long id)
    {
        reservationService.removeReservation(id);
        return "redirect:/admin/booking";
    }
}
