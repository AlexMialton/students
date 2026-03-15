package student.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@ToString(exclude = {"course", "profile"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ManyToOne //(fetch = FetchType.LAZY) ToDo ???
    @JoinColumn(name = "course_id")
    private Course course;

   @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
   private Profile profile;

}
