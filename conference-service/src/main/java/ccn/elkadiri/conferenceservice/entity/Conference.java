package ccn.elkadiri.conferenceservice.entity;


import ccn.elkadiri.conferenceservice.enums.ConferenceType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConferenceType type;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer duree; // en minutes

    @Column(nullable = false)
    private Integer nombreInscrits;

    @Column(nullable = false)
    private Double score;

    @Column(nullable = false)
    private Long keynoteId;

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Review> reviews = new ArrayList<>();

    public void addReview(Review review) {
        reviews.add(review);
        review.setConference(this);
        updateScore();
    }

    public void removeReview(Review review) {
        reviews.remove(review);
        review.setConference(null);
        updateScore();
    }

    private void updateScore() {
        if (reviews.isEmpty()) {
            this.score = 0.0;
        } else {
            this.score = reviews.stream()
                    .mapToInt(Review::getStars)
                    .average()
                    .orElse(0.0);
        }
    }
}