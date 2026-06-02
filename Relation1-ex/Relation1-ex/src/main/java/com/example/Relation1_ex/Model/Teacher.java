package com.example.Relation1_ex.Model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;


    @Column(columnDefinition = "varchar(20)" , nullable = false)
    private String name ;

    @Column(nullable = false)
    private Integer age ;

    @Column(nullable = false , unique = true)
    private String email;

    @Column(nullable = false)
    private Double salary ;

    @OneToOne(mappedBy = "teacher" , cascade = CascadeType.ALL)
    @JsonManagedReference
    private Address address;

    @OneToMany(mappedBy = "teacher" , cascade = CascadeType.ALL)
    private Set<Course> course ;
}
