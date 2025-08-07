package az.edu.itbrains.restoranapp.services.impls;


import az.edu.itbrains.restoranapp.dtos.about.AboutUpdateDto;
import az.edu.itbrains.restoranapp.dtos.chef.ChefAdminDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialAdminDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialCreateDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialUpdateDto;
import az.edu.itbrains.restoranapp.models.About;
import az.edu.itbrains.restoranapp.models.Chef;
import az.edu.itbrains.restoranapp.models.Testimonial;
import az.edu.itbrains.restoranapp.models.User;
import az.edu.itbrains.restoranapp.repositories.TestimonialRepository;
import az.edu.itbrains.restoranapp.services.TestimonialService;
import az.edu.itbrains.restoranapp.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class TestimonialServiceImpl implements TestimonialService {
    private final TestimonialRepository testimonialRepository;
    private final ModelMapper modelMapper;

    public TestimonialServiceImpl(TestimonialRepository testimonialRepository, ModelMapper modelMapper) {
        this.testimonialRepository = testimonialRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Testimonial> getAllTestimonials() {
        return testimonialRepository.findAll();
    }

    @Override
    public List<TestimonialAdminDto> getAdminTestimonial() {
        List<Testimonial> findTestimonials = testimonialRepository.findAll();
        List<TestimonialAdminDto> testimonials = findTestimonials.stream().map(testimonial -> modelMapper.map(testimonial,TestimonialAdminDto.class)).collect(Collectors.toList());
        return testimonials;
    }

    @Override
    public void createTestimonial(TestimonialCreateDto testimonialCreateDto) {
        Testimonial testimonial = modelMapper.map(testimonialCreateDto,Testimonial.class);
        testimonial.setClientName(testimonial.getClientName());
        testimonial.setProfession(testimonial.getProfession());
        testimonial.setImageUrl(testimonial.getImageUrl());
        testimonial.setReview(testimonial.getReview());
        testimonialRepository.save(testimonial);
    }




    @Override
    public TestimonialUpdateDto getUpdateTestimonial(Long id) {
        Testimonial findTestimonial= testimonialRepository.findById(id).orElseThrow();
        TestimonialUpdateDto testimonialUpdateDto = new TestimonialUpdateDto(findTestimonial.getClientName(),findTestimonial.getReview(),findTestimonial.getProfession(),findTestimonial.getImageUrl());
        return testimonialUpdateDto;
    }

    @Override
    public TestimonialUpdateDto updateTestimonial(Long id, TestimonialUpdateDto testimonialUpdateDto) {
        Testimonial findTestimonial = testimonialRepository.findById(id).orElseThrow();
        findTestimonial.setClientName(testimonialUpdateDto.getClientName());
        findTestimonial.setProfession(testimonialUpdateDto.getProfession());
        findTestimonial.setReview(testimonialUpdateDto.getReview());
        findTestimonial.setImageUrl(testimonialUpdateDto.getImageUrl());
        testimonialRepository.save(findTestimonial);
        return testimonialUpdateDto;
    }

    @Override
    public void removeTestimonial(Long id) {
        Testimonial testimonial = testimonialRepository.findById(id).orElseThrow();
        testimonialRepository.delete(testimonial);
    }

    @Override
    public long count() {
        return testimonialRepository.count();
    }


}
