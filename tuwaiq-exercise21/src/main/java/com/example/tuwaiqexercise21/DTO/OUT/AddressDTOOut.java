package com.example.tuwaiqexercise21.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTOOut {
    private String area;
    private String street;
    private Integer buildingNumber;
}
