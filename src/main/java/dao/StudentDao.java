package dao;

import hibernate.HibernateUtil;
import lombok.Cleanup;
import student.entity.Profile;
import student.entity.Student;
import student.entity.Course;

import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    private static StudentDao instance;

    private StudentDao() {}

    public static StudentDao getInstance() {
        if (instance == null) {
            instance = new StudentDao();
        }
        return instance;
    }

    public void addStudent(Student student){
        try (var session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();
            session.persist(student);
            transaction.commit();
        }
    }

    public void addStudentToJavaEnterprise(Student student){
        @Cleanup var session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        String sql = """
                 SELECT id
                         FROM course
                         WHERE name = 'Java Enterprise'
                 """;

        List<Object[]> temp = session.createNativeQuery(sql, Object[].class).getResultList();
        student.setCourse(session.find(Course.class, temp.get(0)[0]));
        session.persist(student);

        session.getTransaction().commit();
    }

    public Student find(Long id) {
        try (var session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();
            Student student = session.find(Student.class, id);
            transaction.commit();
            return student;
        }
    }

    public List<Student> findJavaEnterpriseStudents() {
        @Cleanup var session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        String sql = """
                 SELECT*
                         FROM student
                         INNER JOIN course
                         ON course.id = student.course_id
                         WHERE course.id = (SELECT course.id
                                            FROM course
                                            WHERE name = 'Java Enterprise'
                         )""";

        List<Object[]> temp = session.createNativeQuery(sql, Object[].class).getResultList();

        List<Student> result = new ArrayList<>();
        temp.forEach(row -> result.add(new Student(
                (Long)row[0],
                (String)row[1],
                session.find(Course.class,row[2]),
                session.find(Profile.class,row[3]))));

        session.getTransaction().commit();

        return result;
    }

    public void deleteJavaEnterpriseBelow6(){
        @Cleanup var session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        String sql = """
                SELECT student.id
                          FROM student
                                   INNER JOIN course
                          ON course.id = student.course_id
                                  INNER JOIN profile
                            ON student.id = profile.student_id
                          WHERE course.id = (SELECT course.id
                                             FROM course
                                             WHERE name = 'Java Enterprise')
                          AND (profile.test_score+profile.exam_score)/2<6
                          ;""";

        List<Object[]> temp = session.createNativeQuery(sql, Object[].class).getResultList();
        temp.forEach(row-> session.remove(session.find(Student.class, row[0])));

        session.getTransaction().commit();
    }
}

