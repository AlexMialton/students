package dao;

import hibernate.HibernateUtil;
import student.entity.TrainerCourse;

public class TrainerCourseDao {
    private static TrainerCourseDao instance;

    private TrainerCourseDao() {}

    public static TrainerCourseDao getInstance() {
        if (instance == null) {
            instance = new TrainerCourseDao();
        }
        return instance;
    }
}
