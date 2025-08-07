package az.edu.itbrains.restoranapp.dtos.contact;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactSendDto {
    private Long id;
    @NotNull
    @Size(min = 3, max = 30, message = "Ad minimum 3 maksimum 30 simvoldan ibaret olmalidir.")
    private String name;
    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$",message = "Email formati duzgun deyil")
    private String email;
    @NotNull
    @Size(min = 2,message ="Movzu minimum 2 simvoldan ibaret olmalidir.")
    private String subject;
    @NotNull
    @Size(min = 10, max = 500, message = "Mesaj minimum 10 maksimum 500  simvoldan ibaret olmalidir.")
    private String message;
}
