package com.example.Relation1_ex.Controller;

import com.example.Relation1_ex.Api.ApiResponse;
import com.example.Relation1_ex.DTO.In.StudentDtoIn;
import com.example.Relation1_ex.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService ;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentDtoIn studentDtoIn){

        studentService.addStudent(studentDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    @PutMapping("/update/{studentId}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer studentId , @RequestBody @Valid StudentDtoIn studentDtoIn){

        studentService.updateStudent(studentId, studentDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
    }

    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<?> deleteStudent(Integer studentId){

        studentService.deleteStudent(studentId);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }

    @PutMapping("/change-major/{studentId}/{newMajor}")
    public ResponseEntity<?> changeStudentMajor(@PathVariable Integer studentId , @PathVariable String newMajor){

        studentService.changeStudentMajor(studentId, newMajor);
        return ResponseEntity.status(200).body(new ApiResponse("Student major changed successfully"));
    }






}
