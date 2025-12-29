package ccn.elkadiri.conferenceservice.dto;

import ccn.elkadiri.conferenceservice.enums.ConferenceType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConferenceDTO {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotNull(message = "Le type est obligatoire")
    private ConferenceType type;

    @NotNull(message = "La date est obligatoire")
    @FutureOrPresent(message = "La date doit être dans le présent ou le futur")
    private LocalDate date;

    @NotNull(message = "La durée est obligatoire")
    @Min(value = 30, message = "La durée minimale est de 30 minutes")
    private Integer duree;

    @NotNull(message = "Le nombre d'inscrits est obligatoire")
    @Min(value = 0, message = "Le nombre d'inscrits ne peut être négatif")
    private Integer nombreInscrits;

    private Double score;

    @NotNull(message = "L'ID du keynote est obligatoire")
    private Long keynoteId;

    private KeynoteDTO keynote;

    private List<ReviewDTO> reviews;
}