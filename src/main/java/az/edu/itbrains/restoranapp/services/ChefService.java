package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefCreateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefUpdateDto;
import az.edu.itbrains.restoranapp.models.Chef;
import java.util.List;

public interface ChefService {
    List<Chef> getAllChefs();

    List<ChefAdminDto> getAdminChef();

    void createChef(ChefCreateDto chefCreateDto);

    ChefUpdateDto getUpdateChef(Long id);

    ChefUpdateDto updateChef(Long id, ChefUpdateDto chefUpdateDto);

    void removeTeam(Long id);

    long count();
}
