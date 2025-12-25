package algo.teatimeback.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_card_progress")
@Getter
@Setter
public class UserCardProgressTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserTable user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id", nullable = false)
    private CardTable card;

    @Column(nullable = false)
    private Integer mastery = 0;

    @Column(name = "times_reviewed", nullable = false)
    private Integer timesReviewed = 0;

    @Column(name = "last_reviewed")
    private LocalDateTime lastReviewed;

    @Column(name = "next_review_date")
    private java.time.LocalDate nextReviewDate;

    @Column(name = "is_learned", nullable = false)
    private Boolean isLearned = false;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
