DROP TABLE IF EXISTS AGSLog;
DROP TABLE IF EXISTS ExerciseAssigned;
DROP TABLE IF EXISTS AGSStudent;


create table AGSStudent (
                            username varchar(50) not null,
                            password varchar(50) not null,
                            fullname varchar(200) not null,
                            instructorEmail varchar(100) not null,
                            constraint pkAGSStudent primary key (username)
);
create table ExerciseAssigned (
                                  instructorEmail varchar(100),
                                  exerciseName varchar(100),
                                  maxscore double default 10,
                                  constraint pkCustomExercise primary key
                                      (instructorEmail, exerciseName)
);
create table AGSLog (
                        username varchar(50),
                        exerciseName varchar(100),
                        score double default null,
                        submitted bit default 0,
                        constraint pkLog primary key (username, exerciseName)
);

INSERT INTO ExerciseAssigned VALUES ('t@gmail.com', 'e1', 10);
INSERT INTO ExerciseAssigned VALUES ('t@gmail.com', 'e2', 10);
INSERT INTO ExerciseAssigned VALUES ('c@gmail.com', 'e1', 4);
INSERT INTO ExerciseAssigned VALUES ('c@gmail.com', 'e4', 20);

INSERT INTO AGSStudent VALUES ('abc', 'p1', 'John Roo', 't@gmail.com');
INSERT INTO AGSStudent VALUES ('cde', 'p2', 'Yao Mi', 'c@gmail.com');
INSERT INTO AGSStudent VALUES ('wbc', 'p3', 'F3', 't@gmail.com');

INSERT INTO AGSLog VALUES ('abc', 'e1', 9, 1);
INSERT INTO AGSLog VALUES ('wbc', 'e2', 7, 1);
INSERT INTO AGSLog VALUES ('xyz', 'e3', 4, 1);
INSERT INTO AGSLog VALUES ('Joe', 'e4', 15, 1);