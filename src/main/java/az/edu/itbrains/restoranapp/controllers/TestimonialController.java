package az.edu.itbrains.restoranapp.controllers;


import az.edu.itbrains.restoranapp.models.Testimonial;
import az.edu.itbrains.restoranapp.services.TestimonialService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class TestimonialController {
    private final TestimonialService testimonialService;

    public TestimonialController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping("/testimonial")
    public String showTestimonialsPage(Model model) {
        List<Testimonial> testimonials = testimonialService.getAllTestimonials();
        model.addAttribute("testimonials", testimonials);
        return "testimonial";
    }

//    @PostMapping("/testimonial")
//    public String addComment(@PathVariable Long id, Principal principal, TestimonialCreateDto testimonialCreateDto){
//        String email = principal.getName();
//        testimonialCreateDto.setUserEmail(email);
//        testimonialService.createComment(testimonialCreateDto);
//        return "testimonial.html";
//    }

}
