package az.edu.itbrains.restoranapp.dtos.about;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AboutCreateDto {
    private String title;
    private String description;
    private Long experienceYears;
    private Long masterChefs;
    private String images;
}
