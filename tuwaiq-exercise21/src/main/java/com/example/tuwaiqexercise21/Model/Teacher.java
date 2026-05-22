package com.example.tuwaiqexercise21.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "teacher")

public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(columnDefinition = "varchar(20)", nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private Double salary;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL)
    private Address address;

    @OneToMany(mappedBy = "teacher",cascade = CascadeType.ALL)
    private Set<Course> courses;
}
