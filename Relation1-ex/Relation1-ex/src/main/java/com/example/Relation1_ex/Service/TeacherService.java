package com.example.Relation1_ex.Service;

import com.example.Relation1_ex.Api.ApiException;
import com.example.Relation1_ex.DTO.In.TeacherDtoIn;
import com.example.Relation1_ex.DTO.Out.TeacherDtoOut;
import com.example.Relation1_ex.Model.Teacher;
import com.example.Relation1_ex.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository ;

    public List<TeacherDtoOut> getTeacher(){

        List<TeacherDtoOut> teachers = new ArrayList<>();

        for(Teacher teacher : teacherRepository.findAll()){
            teachers.add(convertToDto(teacher));
        }
        return teachers ;
    }


    public TeacherDtoOut addTeacher(TeacherDtoIn teacherDtoIn){

        Teacher teacher = convertToEntity(teacherDtoIn);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return convertToDto(savedTeacher);
    }


    public TeacherDtoOut updateTeacher(Integer teacherId , TeacherDtoIn teacherDtoIn){

        Teacher oldTeacher = teacherRepository.findTeacherById(teacherId);

        if(oldTeacher == null){
            throw new ApiException("Teacher not found");
        }

        oldTeacher.setName(teacherDtoIn.getName());
        oldTeacher.setAge(teacherDtoIn.getAge());
        oldTeacher.setEmail(teacherDtoIn.getEmail());
        oldTeacher.setSalary(teacherDtoIn.getSalary());

       Teacher updatedTeacher = teacherRepository.save(oldTeacher);
       return convertToDto(updatedTeacher);
    }

    public void deleteTeacher(Integer teacherId){

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);

    }


    public Teacher getTeacherDetails(Integer teacherId){

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        return teacher;
    }


    public TeacherDtoOut convertToDto(Teacher teacher){
        return new TeacherDtoOut(teacher.getId(),teacher.getName() , teacher.getAge() , teacher.getEmail() , teacher.getSalary());
    }


    public Teacher convertToEntity(TeacherDtoIn teacherDtoIn) {

        Teacher teacher = new Teacher();

        teacher.setName(teacherDtoIn.getName());
        teacher.setAge(teacherDtoIn.getAge());
        teacher.setEmail(teacherDtoIn.getEmail());
        teacher.setSalary(teacherDtoIn.getSalary());

        return teacher;
    }

}
