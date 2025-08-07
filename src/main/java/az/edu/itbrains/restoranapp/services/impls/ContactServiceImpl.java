package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.models.Contact;
import az.edu.itbrains.restoranapp.repositories.ContactRepository;
import az.edu.itbrains.restoranapp.services.ContactService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ContactServiceImpl implements ContactService {
    private final ContactRepository contactRepository;
    private final ModelMapper modelMapper;

    public ContactServiceImpl(ContactRepository contactRepository, ModelMapper modelMapper) {
        this.contactRepository = contactRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public void sendEmail(ContactSendDto contactSendDto) {
        Contact contact = new Contact();
        contact.setEmail(contactSendDto.getEmail());
        contact.setName(contactSendDto.getName());
        contact.setMessage(contactSendDto.getMessage());
        contact.setSubject(contactSendDto.getSubject());
        contactRepository.save(contact);
    }

    @Override
    public List<ContactSendDto> getAdminContact() {
        List<Contact> findContacts = contactRepository.findAll();
        List<ContactSendDto> contacts = findContacts.stream().map(contact -> modelMapper.map(contact,ContactSendDto.class)).collect(Collectors.toList());
        return contacts;
    }

    @Override
    public ContactSendDto getViewContact(Long id) {
        Contact findContact = contactRepository.findById(id).orElseThrow();
        ContactSendDto contactSendDto = new ContactSendDto(findContact.getId(), findContact.getName(),findContact.getEmail(),findContact.getSubject(),findContact.getMessage());
        return contactSendDto;
    }

    @Override
    public void removeContact(Long id) {
        Contact contact = contactRepository.findById(id).orElseThrow();
        contactRepository.delete(contact);
    }

    @Override
    public long count() {
        return contactRepository.count();
    }
}
