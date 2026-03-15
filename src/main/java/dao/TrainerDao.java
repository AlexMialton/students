package dao;

import hibernate.HibernateUtil;
import student.entity.Course;
import student.entity.Trainer;
import student.entity.TrainerCourse;

import java.time.LocalDate;
import java.util.List;

public class TrainerDao {
    private static TrainerDao instance;

    private TrainerDao() {}

    public static TrainerDao getInstance() {
        if (instance == null) {
            instance = new TrainerDao();
        }
        return instance;
    }

    public void addTrainer(Trainer trainer, List<Long> ids){
        try (var session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();

            session.persist(trainer);

            for(Long id: ids) {
                TrainerCourse trainerCourse = TrainerCourse.builder()
                        .trainer(trainer)
                        .course(session.find(Course.class, id))
                        .courseStart(LocalDate.now())
                        .build();
                session.persist(trainerCourse);
            }
            transaction.commit();
        }
    }

}

