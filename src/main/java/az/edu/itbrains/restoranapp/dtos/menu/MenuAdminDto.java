package az.edu.itbrains.restoranapp.dtos.menu;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class MenuAdminDto {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
}
