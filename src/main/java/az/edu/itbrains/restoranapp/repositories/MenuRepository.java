package az.edu.itbrains.restoranapp.repositories;

import az.edu.itbrains.restoranapp.models.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByCategory_Name(String categoryName);
    List<Menu> findByCategoryId(Long categoryId);
    Menu findByNameAndPriceAndDescriptionAndImageUrl(String name,Double price,String description,String imageUrl);


}
