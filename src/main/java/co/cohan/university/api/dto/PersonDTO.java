package co.cohan.university.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PersonDTO {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank @Size(max = 20)
    private String documentId;

    @NotBlank @Size(max = 100)
    private String name;

    @Size(max = 20)
    private String phoneNumber;

    @Email @Size(max = 100)
    private String emailAddress;

    @Schema(allowableValues = {"PEND","PROF","STUD"})
    @NotBlank(message = "role is required")
    @Pattern(regexp = "^(PEND|STUD|PROF)$",
            message = "role must be one of: STUD, PROF, PEND")
    private String role;

    @NotNull
    private AddressDTO address;
}
