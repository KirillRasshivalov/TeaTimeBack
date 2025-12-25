package algo.teatimeback.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cards")
@Getter
@Setter
public class CardTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deck_id", nullable = false)
    private DeckTable deck;

    @Column(name = "english_word", nullable = false, length = 100)
    private String englishWord;

    @Column(name = "russian_word", nullable = false, length = 100)
    private String russianWord;

    @Column(name = "example_sentence", columnDefinition = "TEXT")
    private String exampleSentence;

    @Column(length = 100)
    private String transcription;

    @Column(name = "part_of_speech", length = 20)
    private String partOfSpeech;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "audio_url", length = 500)
    private String audioUrl;
}
