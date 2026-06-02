package com.example.Relation1_ex.DTO.Out;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDtoOut {


    private Integer addressId;

    private String area ;

    private String street ;

    private Integer buildingNum ;
}
