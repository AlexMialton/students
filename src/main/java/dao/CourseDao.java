package dao;

import hibernate.HibernateUtil;
import lombok.Cleanup;
import student.entity.Course;

import java.util.List;

public class CourseDao {
    private static CourseDao instance;

    private CourseDao() {}

    public static CourseDao getInstance() {
        if (instance == null) {
            instance = new CourseDao();
        }
        return instance;
    }


    public void removeCourse(String name){
        @Cleanup var session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        String sql = """
                 SELECT id
                         FROM course
                         WHERE name = ?
                 """;

        List<Object[]> courseIdToRemove = session.createNativeQuery(sql, Object[].class)
                                                 .setParameter(1, name)
                                                 .getResultList();
        session.remove(session.find(Course.class, courseIdToRemove.get(0)[0]));

        session.getTransaction().commit();
    }

    public void removeCourse(Course course){
        @Cleanup var session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        course = session.find(Course.class, course.getId()); //for cascade.REMOVE to work, because otherwise cash doesn't know which students belong to this cours
        session.remove(course);

        session.getTransaction().commit();
    }

    public void updateCourse(Course course){
        try (var session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();
            session.merge(course);
            transaction.commit();
        }
    }


    public Course find(Long id) {
        try (var session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();
            Course course = session.find(Course.class, id);
            transaction.commit();
            return course;
        }
    }
}


