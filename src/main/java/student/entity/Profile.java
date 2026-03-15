package student.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@ToString(exclude = "student")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "test_score")
    private Integer testScore;
    @Column(name = "exam_score")
    private Integer examScore;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public void setStudent(Student student){
        this.student = student;
        student.setProfile(this);
    }
}
