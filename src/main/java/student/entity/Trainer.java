package student.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@ToString(exclude = "trainerCourse")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Builder.Default
    @OneToMany(mappedBy = "trainer", orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TrainerCourse> trainerCourse = new ArrayList<>();

}
