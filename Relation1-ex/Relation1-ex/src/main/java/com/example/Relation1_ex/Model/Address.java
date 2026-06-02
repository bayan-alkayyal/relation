package com.example.Relation1_ex.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    @Id
    private Integer id ;


    @Column(nullable = false)
    private String area ;

    @Column(nullable = false)
    private String street ;

    @Column(nullable = false)
    private Integer buildingNum ;

    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonBackReference
    private Teacher teacher ;

}
