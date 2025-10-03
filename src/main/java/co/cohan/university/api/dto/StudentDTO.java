package co.cohan.university.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class StudentDTO extends PersonDTO {

    @NotBlank @Size(max = 20)
    private String studentNumber;

    @DecimalMin("0.00") @DecimalMax("5.00")
    private BigDecimal averageMark;
}
