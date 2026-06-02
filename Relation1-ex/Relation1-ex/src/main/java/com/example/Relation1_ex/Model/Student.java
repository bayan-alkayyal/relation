package com.example.Relation1_ex.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @Column(nullable = false)
    private String name ;

    @Column(nullable = false)
    private Integer age ;

    @Column(nullable = false)
    private String major ;

  @ManyToMany(mappedBy = "students")
    private Set<Course> courses ;
}
