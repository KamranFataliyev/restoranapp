package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.service.ServiceAdminDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceCreateDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceUpdateDto;
import az.edu.itbrains.restoranapp.models.Services;


import java.util.List;

public interface ServiceService {
    List<Services> getAllServices();

    List<ServiceAdminDto> getAdminServices();

    void createService(ServiceCreateDto serviceCreateDto);

    ServiceUpdateDto getUpdateService(Long id);

    ServiceUpdateDto updateChef(Long id, ServiceUpdateDto serviceUpdateDto);

    void removeService(Long id);

    long count();
}
