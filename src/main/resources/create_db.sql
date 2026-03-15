create table course(
                       id bigserial primary key,
                       name varchar(32)

);

create table student(
                        id bigserial primary key,
                        name varchar(32),
                        course_id INT REFERENCES course(id)
);

create table profile(
                        id bigserial primary key,
                        student_id bigint not null unique references student(id),
                        test_score int,
                        exam_score int

);

create table trainer(
                        id bigserial primary key,
                        name varchar(32)


);

create table trainer_course(
                               id bigserial primary key,
                               trainer_id bigint references trainer(id),
                               course_id bigint references course(id),
                               course_start date

);