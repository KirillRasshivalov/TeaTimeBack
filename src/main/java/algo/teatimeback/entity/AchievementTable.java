package algo.teatimeback.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "achievements")
@Getter
@Setter
public class AchievementTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false, length = 50)
    private String type;

    @Column(name = "requirement_value", nullable = false)
    private Integer requirementValue;

    @Column(name = "experience_reward", nullable = false)
    private Integer experienceReward = 50;

    @Column(name = "icon_url", length = 500)
    private String iconUrl;
}
