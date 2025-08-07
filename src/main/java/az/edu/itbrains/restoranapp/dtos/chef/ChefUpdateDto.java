package az.edu.itbrains.restoranapp.dtos.chef;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChefUpdateDto {
    private String fullName;
    private String designation;
    private String imageUrl;
}