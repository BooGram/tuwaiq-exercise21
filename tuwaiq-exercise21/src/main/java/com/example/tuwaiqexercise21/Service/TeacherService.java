package com.example.tuwaiqexercise21.Service;

import com.example.tuwaiqexercise21.Api.ApiException;
import com.example.tuwaiqexercise21.DTO.IN.TeacherDTOIN;
import com.example.tuwaiqexercise21.DTO.OUT.AddressDTOOut;
import com.example.tuwaiqexercise21.DTO.OUT.CourseDTOOut;
import com.example.tuwaiqexercise21.DTO.OUT.TeacherDTOOut;
import com.example.tuwaiqexercise21.Model.Address;
import com.example.tuwaiqexercise21.Model.Teacher;
import com.example.tuwaiqexercise21.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<TeacherDTOOut> getAllTeachers() {
        return teacherRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TeacherDTOOut getTeacherById(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        return convertToDTO(teacher);
    }

    public void addTeacher(TeacherDTOIN teacherDTOIN) {
        if (teacherRepository.findTeacherByEmail(teacherDTOIN.getEmail()) != null) {
            throw new ApiException("Email already exists");
        }

        Teacher teacher = new Teacher();
        teacher.setName(teacherDTOIN.getName());
        teacher.setAge(teacherDTOIN.getAge());
        teacher.setEmail(teacherDTOIN.getEmail());
        teacher.setSalary(teacherDTOIN.getSalary());

        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, TeacherDTOIN teacherDTOIN) {
        Teacher oldTeacher = teacherRepository.getTeacherById(id);

        if (oldTeacher == null) {
            throw new ApiException("Teacher not found");
        }

        Teacher emailTeacher = teacherRepository.findTeacherByEmail(teacherDTOIN.getEmail());

        if (emailTeacher != null && !emailTeacher.getId().equals(id)) {
            throw new ApiException("Email already exists");
        }

        oldTeacher.setName(teacherDTOIN.getName());
        oldTeacher.setAge(teacherDTOIN.getAge());
        oldTeacher.setEmail(teacherDTOIN.getEmail());
        oldTeacher.setSalary(teacherDTOIN.getSalary());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.getTeacherById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);
    }

    private TeacherDTOOut convertToDTO(Teacher teacher) {
        Address address = teacher.getAddress();

        AddressDTOOut addressDTOOut = null;
        if (address != null) {
            addressDTOOut = new AddressDTOOut(
                    address.getArea(),
                    address.getStreet(),
                    address.getBuildingNumber()
            );
        }

        List<CourseDTOOut> coursesDTOOut = null;
        if (teacher.getCourses() != null) {
            coursesDTOOut = teacher.getCourses()
                    .stream()
                    .map(c -> new CourseDTOOut(c.getId(), c.getName(), teacher.getName()))
                    .collect(Collectors.toList());
        }

        return new TeacherDTOOut(
                teacher.getId(),
                teacher.getName(),
                teacher.getAge(),
                teacher.getEmail(),
                teacher.getSalary(),
                addressDTOOut,
                coursesDTOOut
        );
    }
}