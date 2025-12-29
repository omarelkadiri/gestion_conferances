package ccn.elkadiri.conferenceservice.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDTO {

    private Long id;

    private LocalDate date;

    @NotBlank(message = "Le texte de la review est obligatoire")
    @Size(max = 1000, message = "Le texte ne peut dépasser 1000 caractères")
    private String texte;

    @NotNull(message = "La note est obligatoire")
    @Min(value = 1, message = "La note minimale est 1")
    @Max(value = 5, message = "La note maximale est 5")
    private Integer stars;

    private Long conferenceId;
}