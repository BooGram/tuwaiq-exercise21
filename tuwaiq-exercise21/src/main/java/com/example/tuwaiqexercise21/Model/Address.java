package com.example.tuwaiqexercise21.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "address")
public class Address {

    @Id
    private Integer id;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String area;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String street;

    @Column(columnDefinition = "varchar(20)", nullable = false)
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private Teacher teacher;
}
