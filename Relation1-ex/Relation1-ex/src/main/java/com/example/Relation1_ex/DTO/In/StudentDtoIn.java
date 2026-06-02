package com.example.Relation1_ex.DTO.In;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDtoIn {


    @NotEmpty(message = "Name is required")
    private String name ;

    @NotNull(message = "Age is required")
    private Integer age ;

    @NotEmpty(message = "Major is required")
    private String major ;


}
