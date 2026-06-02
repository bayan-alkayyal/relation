package com.example.Relation1_ex.DTO.In;

import jakarta.persistence.Column;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDtoIn {

    private Integer teacherId;

    @NotEmpty(message = "Area can not be empty")
    private String area ;

    @NotEmpty(message = "Street can not be empty")
    private String street ;

    @NotNull(message = "Building number can not be empty")
    private Integer buildingNum ;


}
