import dao.CourseDao;
import dao.StudentDao;
import dao.TrainerDao;

import org.junit.jupiter.api.Test;
import student.entity.Course;
import student.entity.Student;
import student.entity.Trainer;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HibernateExercise3 {

    @Test
    public void findJavaEnterpriseStudentsTest(){
        List<Long> students = Arrays.asList(StudentDao.getInstance().find(1L).getId(),
                                               StudentDao.getInstance().find(2L).getId());

       assertEquals(Arrays.asList(1L, 2L), students);
    }

    @Test
    public void deleteJavaEnterpriseBelow6Test(){
        StudentDao.getInstance().deleteJavaEnterpriseBelow6();
        assertTrue(Optional.ofNullable(StudentDao.getInstance().find(2L)).isEmpty());
    }

    @Test
    public void addStudentToJavaEnterpriseTest(){
        StudentDao.getInstance().addStudentToJavaEnterprise(Student.builder()
                .name("Karl Uhlmann")
                .build());

        List<Student> javaStudents = StudentDao.getInstance().findJavaEnterpriseStudents();
        List<String> names = javaStudents.stream().map(Student::getName).toList();
        assertTrue(names.contains("Karl Uhlmann"));
    }

    @Test
    public void removeCourseWithNameTest(){ // all students from this will be also removed
        CourseDao.getInstance().removeCourse("Java Enterprise");
        assertTrue(Optional.ofNullable(CourseDao.getInstance().find(1L)).isEmpty());

    }

    @Test
    public void addTrainerTest(){
        Trainer trainer = Trainer.builder()
                .name("Johannes Lahr")
                .build();
        TrainerDao.getInstance().addTrainer(trainer, Arrays.asList(1L, 2L, 3L));

    }

    @Test
    public void updateCourseTest(){
        Course course = Course.builder()
                .id(5L)
                .name("Cyber Security")
                .build();

        CourseDao.getInstance().updateCourse(course);
        assertEquals("Cyber Security", CourseDao.getInstance().find(5L).getName());

    }

    @Test
    public void removeCourseTest(){ // all students from this will be also removed
        Course course = Course.builder()
                .id(5L)
                .name("Cyber Security")
                .build();

        CourseDao.getInstance().removeCourse(course);
        assertTrue(Optional.ofNullable(CourseDao.getInstance().find(5L)).isEmpty());
    }
}
