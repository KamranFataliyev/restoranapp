package az.edu.itbrains.restoranapp.services;


import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialAdminDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialCreateDto;
import az.edu.itbrains.restoranapp.dtos.testimonial.TestimonialUpdateDto;
import az.edu.itbrains.restoranapp.models.Testimonial;

import java.util.List;


public interface TestimonialService {
    List<Testimonial> getAllTestimonials();;

    List<TestimonialAdminDto> getAdminTestimonial();

    void createTestimonial(TestimonialCreateDto testimonialCreateDto);

    TestimonialUpdateDto getUpdateTestimonial(Long id);

    TestimonialUpdateDto updateTestimonial(Long id, TestimonialUpdateDto testimonialUpdateDto);

    void removeTestimonial(Long id);

    long count();
}
