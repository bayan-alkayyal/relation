package com.example.Relation1_ex.Controller;

import com.example.Relation1_ex.Api.ApiResponse;
import com.example.Relation1_ex.DTO.In.CourseDtoIn;
import com.example.Relation1_ex.DTO.In.TeacherDtoIn;
import com.example.Relation1_ex.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService ;

    @GetMapping("/get")
    public ResponseEntity<?> getCourse(){
        return ResponseEntity.status(200).body(courseService.getCourse());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid CourseDtoIn courseDtoIn){

        courseService.addCourse(courseDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer courseId, @RequestBody @Valid CourseDtoIn courseDtoIn){

        courseService.updateCourse(courseId,courseDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer courseId ){

        courseService.deleteCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }

    @GetMapping("/get-teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherNameByCourseId(@PathVariable Integer courseId){

        String name = courseService.getTeacherNameByCourseId(courseId);
        return ResponseEntity.status(200).body(Map.of("teacherName", name));
    }

    @PutMapping("/assign/{courseId}/{studentId}")
    public ResponseEntity<?> assignCourseToStudent(@PathVariable Integer courseId , @PathVariable Integer studentId){

        courseService.assignCourseToStudent(courseId, studentId);
        return ResponseEntity.status(200).body(new ApiResponse("Course assigned to student successfully"));
    }

    @GetMapping("/get-student/{courseId}")
    public ResponseEntity<?> getStudentsByCourseId(@PathVariable Integer courseId){

        return ResponseEntity.status(200).body(courseService.getStudentsByCourseId(courseId));
    }

}
