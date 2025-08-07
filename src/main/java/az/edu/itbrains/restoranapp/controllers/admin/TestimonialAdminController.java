package az.edu.itbrains.restoranapp.controllers.admin;

import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceCreateDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialAdminDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialCreateDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialUpdateDto;
import az.edu.itbrains.restoranapp.services.ChefService;
import az.edu.itbrains.restoranapp.services.TestimonialService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class TestimonialAdminController {

    private final TestimonialService testimonialService;


    public TestimonialAdminController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping("/admin/testimonial")
    public String index(Model model) {
        List<TestimonialAdminDto> testimonialAdminDtoList = testimonialService.getAdminTestimonial();
        model.addAttribute("testimonials", testimonialAdminDtoList);
        return "/admin/testimonial/index";
    }

    @GetMapping("admin/testimonial/create")
    public String create(){
        return "/admin/testimonial/create";
    }

    @PostMapping("admin/testimonial/create")
    public String create(TestimonialCreateDto testimonialCreateDto){
        testimonialService.createTestimonial(testimonialCreateDto);
        return "redirect:/admin/testimonial";
    }
    @GetMapping("/admin/testimonial/edit/{id}")
    public String update(@PathVariable Long id , Model model) {
        TestimonialUpdateDto testimonialUpdateDto = testimonialService.getUpdateTestimonial(id);
        model.addAttribute("testimonial", testimonialUpdateDto);
        return "admin/testimonial/update";
    }

    @PostMapping("admin/testimonial/edit/{id}")
    public String update(@PathVariable Long id, TestimonialUpdateDto testimonialUpdateDto) {
        TestimonialUpdateDto testimonial = testimonialService.updateTestimonial(id,testimonialUpdateDto);
        return "redirect:/admin/testimonial";
    }

    @GetMapping("/admin/testimonial/remove/{id}")
    public String deleteTestimonial(@PathVariable Long id)
    {
        return "admin/testimonial/remove";
    }

    @PostMapping("/admin/testimonial/remove/{id}")
    public String removeTestimonial(@PathVariable Long id)
    {
        testimonialService.removeTestimonial(id);
        return "redirect:/admin/testimonial";
    }


}
