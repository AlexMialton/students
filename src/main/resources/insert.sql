INSERT INTO course (name) VALUES
                              ('Java Enterprise'),
                              ('Python for Data Science'),
                              ('Web Design Basics'),
                              ('Cloud Architecture'),
                              ('Cyber Security');

INSERT INTO student (name, course_id) VALUES
                                          ('Max Mustermann', 1),
                                          ('Erika Musterfrau', 1),
                                          ('John Doe', 2),
                                          ('Jane Smith', 3),
                                          ('Alice Wonderland', 4);

INSERT INTO profile (student_id, test_score, exam_score) VALUES
                                                             (1, 4, 1),
                                                             (2, 3, 6),
                                                             (3, 5, 3),
                                                             (4, 2, 5),
                                                             (5, 1, 6);
INSERT INTO trainer (name) VALUES
                               ('Dr. Schmidt'),
                               ('Prof. Weber'),
                               ('Maria Garcia'),
                               ('Thomas Müller'),
                               ('Sarah Connor');

INSERT INTO trainer_course (trainer_id, course_id, course_start) VALUES
                                                                     (1, 1, '2024-01-15'),
                                                                     (2, 2, '2024-02-01'),
                                                                     (3, 3, '2024-03-10'),
                                                                     (4, 4, '2024-04-01'),
                                                                     (5, 5, '2024-05-20');