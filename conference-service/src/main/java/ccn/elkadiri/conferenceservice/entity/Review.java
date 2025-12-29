package ccn.elkadiri.conferenceservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false, length = 1000)
    private String texte;

    @Column(nullable = false)
    private Integer stars; // 1 à 5

    @ManyToOne
    @JoinColumn(name = "conference_id", nullable = false)
    private Conference conference;
}