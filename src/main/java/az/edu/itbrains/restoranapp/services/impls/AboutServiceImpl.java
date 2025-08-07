package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.dtos.about.AboutAdminDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutCreateDto;
import az.edu.itbrains.restoranapp.dtos.about.AboutUpdateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.models.About;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.repositories.AboutRepository;
import az.edu.itbrains.restoranapp.services.AboutService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AboutServiceImpl implements AboutService {
    private final AboutRepository aboutRepository;
    private final ModelMapper modelMapper;

    public AboutServiceImpl(AboutRepository aboutRepository, ModelMapper modelMapper) {
        this.aboutRepository = aboutRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<About> getAllAboutInfo() {
        return aboutRepository.findAll();
    }

    @Override
    public List<AboutAdminDto> getAdminAbout() {
        List<About> findAbouts = aboutRepository.findAll();
        List<AboutAdminDto> abouts = findAbouts.stream().map(about -> modelMapper.map(about,AboutAdminDto.class)).collect(Collectors.toList());
        return abouts;
    }

    @Override
    public void createAbout(AboutCreateDto aboutCreateDto) {
        About about = modelMapper.map(aboutCreateDto,About.class);
        about.setTitle(about.getTitle());
        about.setDescription(about.getDescription());
        about.setExperienceYears(about.getExperienceYears());
        about.setMasterChefs(about.getMasterChefs());
        about.setImages(about.getImages());
        aboutRepository.save(about);
    }

    @Override
    public AboutUpdateDto getUpdateAbout(Long id) {
        About findAbout= aboutRepository.findById(id).orElseThrow();
        AboutUpdateDto aboutUpdateDto = new AboutUpdateDto(findAbout.getTitle(),findAbout.getDescription(),findAbout.getExperienceYears(),findAbout.getMasterChefs(),findAbout.getImages());
        return aboutUpdateDto;
    }

    @Override
    public AboutUpdateDto updateAbout(Long id, AboutUpdateDto aboutUpdateDto) {
        About findAbout = aboutRepository.findById(id).orElseThrow();
        findAbout.setTitle(aboutUpdateDto.getTitle());
        findAbout.setDescription(aboutUpdateDto.getDescription());
        findAbout.setExperienceYears(aboutUpdateDto.getExperienceYears());
        findAbout.setMasterChefs(aboutUpdateDto.getMasterChefs());
        findAbout.setImages(aboutUpdateDto.getImages());
        aboutRepository.save(findAbout);
        return aboutUpdateDto;
    }

    @Override
    public void removeAbout(Long id) {
        About about = aboutRepository.findById(id).orElseThrow();
        aboutRepository.delete(about);

    }

    @Override
    public long count() {
        return aboutRepository.count();
    }
}
