package az.edu.itbrains.restoranapp.services;

import az.edu.itbrains.restoranapp.dtos.about.AboutAdminDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutCreateDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutUpdateDto;
import az.edu.itbrains.restoranapp.models.About;

import java.util.List;

public interface AboutService {
    List<About> getAllAboutInfo();

    List<AboutAdminDto> getAdminAbout();

    void createAbout(AboutCreateDto aboutCreateDto);

    AboutUpdateDto getUpdateAbout(Long id);

    AboutUpdateDto updateAbout(Long id, AboutUpdateDto aboutUpdateDto);

    void removeAbout(Long id);

    long count();
}
