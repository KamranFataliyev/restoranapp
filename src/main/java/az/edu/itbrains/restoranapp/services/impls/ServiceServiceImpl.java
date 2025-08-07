package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.service.ServiceAdminDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceCreateDto;
import az.edu.itbrains.restoranapp.dtos.service.ServiceUpdateDto;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.models.Services; // Yeni model adı
import az.edu.itbrains.restoranapp.repositories.ServiceRepository;
import az.edu.itbrains.restoranapp.services.ServiceService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceServiceImpl implements ServiceService {
    private final ServiceRepository serviceRepository;
    private final ModelMapper modelMapper;

    public ServiceServiceImpl(ServiceRepository serviceRepository, ModelMapper modelMapper) {
        this.serviceRepository = serviceRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Services> getAllServices() {
        return serviceRepository.findAll();
    }

    @Override
    public List<ServiceAdminDto> getAdminServices() {
        List<Services> findServices = serviceRepository.findAll();
        List<ServiceAdminDto> services = findServices.stream().map(service -> modelMapper.map(service,ServiceAdminDto.class)).collect(Collectors.toList());
        return services;
    }

    @Override
    public void createService(ServiceCreateDto serviceCreateDto) {
        Services services = modelMapper.map(serviceCreateDto,Services.class);
        services.setName(services.getName());
        services.setDescription(serviceCreateDto.getDescription());
        services.setIcon(services.getIcon());
        serviceRepository.save(services);
    }

    @Override
    public ServiceUpdateDto getUpdateService(Long id) {
        Services findService = serviceRepository.findById(id).orElseThrow();
        ServiceUpdateDto serviceUpdateDto = new ServiceUpdateDto(findService.getName(), findService.getDescription(), findService.getIcon());
        return serviceUpdateDto;
    }

    @Override
    public ServiceUpdateDto updateChef(Long id, ServiceUpdateDto serviceUpdateDto) {
        Services findService = serviceRepository.findById(id).orElseThrow();
        findService.setName(serviceUpdateDto.getName());
        findService.setDescription(serviceUpdateDto.getDescription());
        findService.setIcon(serviceUpdateDto.getIcon());
        serviceRepository.save(findService);
        return serviceUpdateDto;
    }

    @Override
    public void removeService(Long id) {
        Services services = serviceRepository.findById(id).orElseThrow();
        serviceRepository.delete(services);

    }

    @Override
    public long count() {
        return serviceRepository.count();
    }
}
