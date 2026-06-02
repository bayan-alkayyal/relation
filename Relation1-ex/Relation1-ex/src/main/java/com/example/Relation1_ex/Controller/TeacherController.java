package com.example.Relation1_ex.Controller;

import com.example.Relation1_ex.Api.ApiResponse;
import com.example.Relation1_ex.DTO.In.TeacherDtoIn;
import com.example.Relation1_ex.Model.Address;
import com.example.Relation1_ex.Model.Teacher;
import com.example.Relation1_ex.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping("/get")
    public ResponseEntity<?> getTeacher(){
        return ResponseEntity.status(200).body(teacherService.getTeacher());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid TeacherDtoIn teacherDtoIn){

        teacherService.addTeacher(teacherDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));
    }

    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer teacherId, @RequestBody @Valid TeacherDtoIn teacherDtoIn){

        teacherService.updateTeacher(teacherId, teacherDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer teacherId){

        teacherService.deleteTeacher(teacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
    }

    @GetMapping("/get-detail/{teacherId}")
    public ResponseEntity<?> getTeacherDetails(@PathVariable Integer teacherId){
        return ResponseEntity.status(200).body(teacherService.getTeacherDetails(teacherId));
    }
}
