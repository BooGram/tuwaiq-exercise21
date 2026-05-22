package com.example.tuwaiqexercise21.Service;

import com.example.tuwaiqexercise21.Api.ApiException;
import com.example.tuwaiqexercise21.DTO.IN.CourseDTOIN;
import com.example.tuwaiqexercise21.DTO.OUT.CourseDTOOut;
import com.example.tuwaiqexercise21.Model.Course;
import com.example.tuwaiqexercise21.Model.Teacher;
import com.example.tuwaiqexercise21.Repository.CourseRepository;
import com.example.tuwaiqexercise21.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<CourseDTOOut> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(c -> new CourseDTOOut(
                        c.getId(),
                        c.getName(),
                        c.getTeacher() != null ? c.getTeacher().getName() : null
                ))
                .collect(Collectors.toList());
    }

    public void addCourse(Integer teacherId, CourseDTOIN courseDTOIN) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        Course course = new Course();
        course.setName(courseDTOIN.getName());
        course.setTeacher(teacher);

        courseRepository.save(course);
    }

    public void updateCourse(Integer courseId, CourseDTOIN courseDTOIN) {
        Course oldCourse = courseRepository.findCourseById(courseId);

        if (oldCourse == null) {
            throw new ApiException("Course not found");
        }

        oldCourse.setName(courseDTOIN.getName());
        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        courseRepository.delete(course);
    }

    public String getTeacherNameByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        if (course.getTeacher() == null) {
            throw new ApiException("This course has no teacher assigned");
        }

        return course.getTeacher().getName();
    }
}

