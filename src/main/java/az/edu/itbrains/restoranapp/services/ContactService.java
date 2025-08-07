package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.contact.ContactSendDto;

import java.util.List;

public interface ContactService {

    void sendEmail(ContactSendDto contactSendDto);

    List<ContactSendDto> getAdminContact();

    ContactSendDto getViewContact(Long id);

    void removeContact(Long id);

    long count();
}
