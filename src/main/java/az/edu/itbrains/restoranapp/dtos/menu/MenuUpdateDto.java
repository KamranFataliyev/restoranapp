package az.edu.itbrains.restoranapp.dtos.menu;


import az.edu.itbrains.restoranapp.models.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuUpdateDto {
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Category category;


}
