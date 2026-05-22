package com.example.tuwaiqexercise21.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseDTOIN {

    @NotEmpty(message = "Course name must not be empty")
    private String name;
}
