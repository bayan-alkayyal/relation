package com.example.Relation1_ex.DTO.In;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDtoIn {

    @NotNull(message = "Teacher id can not be empty")
    private Integer teacherId;

    @NotEmpty(message = "Name can not be empty")
    private String name ;

}
