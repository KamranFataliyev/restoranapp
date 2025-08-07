package az.edu.itbrains.restoranapp.controllers.admin;


import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;
import az.edu.itbrains.restoranapp.dtos.menu.MenuCreateDto;
import az.edu.itbrains.restoranapp.services.ContactService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ContactAdminController {

    private final ContactService contactService;

    public ContactAdminController(ContactService contactService) {
        this.contactService = contactService;
    }


    @GetMapping("/admin/contact")
    public String index(Model model) {
        List<ContactSendDto> contactSendDtoList = contactService.getAdminContact();
        model.addAttribute("contacts", contactSendDtoList);
        return "/admin/contact/index";
    }


    @GetMapping("/admin/contact/view/{id}")
    public String view(@PathVariable Long id , Model model) {
        ContactSendDto contactSendDto = contactService.getViewContact(id);
        model.addAttribute("contacts", contactSendDto);
        return "admin/contact/view";
    }

    @GetMapping("/admin/contact/remove/{id}")
    public String deleteContact(@PathVariable Long id)
    {
        return "admin/contact/remove";
    }

    @PostMapping("/admin/contact/remove/{id}")
    public String removeContact(@PathVariable Long id)
    {
        contactService.removeContact(id);
        return "redirect:/admin/contact";
    }

}
