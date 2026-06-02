package com.example.Relation1_ex.DTO.Out;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDtoOut {

    private Integer id ;

    private String name ;

    private Integer age ;

    private String email;

    private Double salary ;


}
