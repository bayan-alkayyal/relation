package com.example.Relation1_ex.DTO.In;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDtoIn {

    @NotEmpty(message = "Name can not be empty")
    private String name ;


    @NotNull(message = "Age can not be empty")
    private Integer age ;

    @NotEmpty(message = "Email can not be empty")
    @Email
    private String email;

    @NotNull(message = "Salary can not be empty")
    @Positive
    private Double salary ;

}
