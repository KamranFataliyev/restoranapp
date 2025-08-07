package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefCreateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.repositories.ChefRepository;
import az.edu.itbrains.restoranapp.services.ChefService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChefServiceImpl implements ChefService {
    private final ChefRepository chefRepository;
    private final ModelMapper modelMapper;

    public ChefServiceImpl(ChefRepository chefRepository, ModelMapper modelMapper) {
        this.chefRepository = chefRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Chef> getAllChefs() {
        return chefRepository.findAll();
    }

    @Override
    public List<ChefAdminDto> getAdminChef() {
        List<Chef> findChefs = chefRepository.findAll();
        List<ChefAdminDto> chefs = findChefs.stream().map(chef -> modelMapper.map(chef,ChefAdminDto.class)).collect(Collectors.toList());
        return chefs;
    }

    @Override
    public void createChef(ChefCreateDto chefCreateDto) {

        Chef chef = modelMapper.map(chefCreateDto,Chef.class);
        chef.setFullName(chef.getFullName());
        chef.setDesignation(chef.getDesignation());
        chef.setImageUrl(chef.getImageUrl());
        chefRepository.save(chef);


    }

    @Override
    public ChefUpdateDto getUpdateChef(Long id) {
        Chef findChef = chefRepository.findById(id).orElseThrow();
        ChefUpdateDto chefUpdateDto = new ChefUpdateDto(findChef.getFullName(), findChef.getDesignation(), findChef.getImageUrl());
        return chefUpdateDto;
    }

    @Override
    public ChefUpdateDto updateChef(Long id, ChefUpdateDto chefUpdateDto) {
        Chef findChef = chefRepository.findById(id).orElseThrow();
        findChef.setFullName(chefUpdateDto.getFullName());
        findChef.setDesignation(chefUpdateDto.getDesignation());
        findChef.setImageUrl(chefUpdateDto.getImageUrl());
        chefRepository.save(findChef);
        return chefUpdateDto;
    }

    @Override
    public void removeTeam(Long id) {
        Chef chef = chefRepository.findById(id).orElseThrow();
        chefRepository.delete(chef);
    }

    @Override
    public long count() {
        return chefRepository.count();
    }
}
