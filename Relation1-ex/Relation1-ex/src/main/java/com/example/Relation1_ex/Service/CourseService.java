package com.example.Relation1_ex.Service;

import com.example.Relation1_ex.Api.ApiException;
import com.example.Relation1_ex.DTO.In.CourseDtoIn;
import com.example.Relation1_ex.DTO.Out.CourseDtoOut;
import com.example.Relation1_ex.Model.Course;
import com.example.Relation1_ex.Model.Student;
import com.example.Relation1_ex.Model.Teacher;
import com.example.Relation1_ex.Repository.CourseRepository;
import com.example.Relation1_ex.Repository.StudentRepository;
import com.example.Relation1_ex.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;


    public List<CourseDtoOut> getCourse(){

        List<CourseDtoOut> courses = new ArrayList<>();

        for(Course course : courseRepository.findAll()){
            courses.add(convertToDto(course));
        }
        return courses ;
    }

    public CourseDtoOut addCourse(CourseDtoIn courseDtoIn){

        Course course = convertToEntity(courseDtoIn);

        Course savedCourse = courseRepository.save(course);

        return convertToDto(savedCourse);
    }


    public CourseDtoOut updateCourse(Integer courseId , CourseDtoIn courseDtoIn){

        Course oldCourse = courseRepository.findCourseById(courseId);

        if(oldCourse == null){
            throw new ApiException("Course not found");
        }

        Teacher teacher = teacherRepository.findTeacherById(courseDtoIn.getTeacherId());

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }


        oldCourse.setName(courseDtoIn.getName());
        oldCourse.setTeacher(teacher);

        Course updatedCourse = courseRepository.save(oldCourse);

        return convertToDto(updatedCourse);

    }

    public void deleteCourse(Integer courseId){

        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course not found");
        }

        courseRepository.delete(course);
    }

    public String getTeacherNameByCourseId(Integer courseId) {

        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course not found");
        }

        return course.getTeacher().getName();
    }


    public CourseDtoOut convertToDto(Course course){
        return new CourseDtoOut(course.getId(),course.getName());
    }

    public Course convertToEntity(CourseDtoIn courseDtoIn){

        Teacher teacher = teacherRepository.findTeacherById(courseDtoIn.getTeacherId());

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        Course course = new Course();

        course.setName(courseDtoIn.getName());
        course.setTeacher(teacher);

        return course;
    }

    public void assignCourseToStudent(Integer courseId , Integer studentId){

        Course course = courseRepository.findCourseById(courseId);
        Student student = studentRepository.findStudentById(studentId);

        if(course == null || student == null){
            throw new ApiException("can not assign");
        }

        course.getStudents().add(student);
        student.getCourses().add(course);

        courseRepository.save(course);
        studentRepository.save(student);
    }


    public Set<Student> getStudentsByCourseId(Integer courseId){

        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course not found");
        }


        return course.getStudents();
    }


}
