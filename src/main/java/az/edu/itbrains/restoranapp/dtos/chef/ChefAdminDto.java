package az.edu.itbrains.restoranapp.dtos.chef;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChefAdminDto {
    private Long id;
    private String fullName;
    private String designation;
    private String imageUrl;

}
