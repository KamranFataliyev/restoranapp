package az.edu.itbrains.restoranapp.controllers;

import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;
import az.edu.itbrains.restoranapp.dtos.reservation.ReservationSendDto;
import az.edu.itbrains.restoranapp.services.ReservationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/booking")
    public String book(Model model, String success){
        model.addAttribute("reservationSendDto", new ReservationSendDto());
        if(success!=null){
            model.addAttribute("success",true);
        }else{
            model.addAttribute("success",false);
        }
        return "booking.html";
    }

    @PostMapping("/booking")
    public String book(@Valid ReservationSendDto reservationSendDto, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "booking.html";
        }
        reservationService.sendEmail(reservationSendDto);
        return "redirect:/booking?success=true";


    }
}
