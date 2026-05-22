package com.example.tuwaiqexercise21.Repository;

import com.example.tuwaiqexercise21.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    Teacher findTeacherById(Integer id);

    Teacher getTeacherById(Integer id);

    Teacher findTeacherByEmail(String email);
}
