package com.example.Relation1_ex.Service;

import com.example.Relation1_ex.Api.ApiException;
import com.example.Relation1_ex.DTO.In.StudentDtoIn;
import com.example.Relation1_ex.Model.Course;
import com.example.Relation1_ex.Model.Student;
import com.example.Relation1_ex.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository ;

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public void addStudent(StudentDtoIn studentDtoIn){

        Student student = new Student();

        student.setName(studentDtoIn.getName());
        student.setAge(studentDtoIn.getAge());
        student.setMajor(studentDtoIn.getMajor());

        studentRepository.save(student);
    }

    public void updateStudent(Integer studentId , StudentDtoIn studentDtoIn){

        Student oldStudent = studentRepository.findStudentById(studentId);

        if(oldStudent == null){
            throw new ApiException("Student not found");
        }

        oldStudent.setName(studentDtoIn.getName());
        oldStudent.setAge(studentDtoIn.getAge());
        oldStudent.setMajor(studentDtoIn.getMajor());

        studentRepository.save(oldStudent);

    }

    public void deleteStudent(Integer studentId){

        Student student = studentRepository.findStudentById(studentId);

        if(student == null){
            throw new ApiException("Student not found");
        }

        if(student.getCourses() != null){

            for(Course course : student.getCourses()){
                course.getStudents().remove(student);
            }
        }

        studentRepository.delete(student);
    }

    public void changeStudentMajor(Integer studentId , String newMajor){

        Student student = studentRepository.findStudentById(studentId);

        if(student == null){
            throw new ApiException("Student not found");
        }

        student.setMajor(newMajor);

        if(student.getCourses() != null){

            for (Course course : student.getCourses()){
                course.getStudents().remove(student);
            }

            student.getCourses().clear();
        }

        studentRepository.save(student);

    }


}
