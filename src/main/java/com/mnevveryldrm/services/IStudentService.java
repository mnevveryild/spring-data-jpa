package com.mnevveryldrm.services;

import com.mnevveryldrm.dto.DtoStudent;
import com.mnevveryldrm.dto.DtoStudentIU;

import java.util.List;

public interface IStudentService {

    public DtoStudent saveStudent(DtoStudentIU student);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id , DtoStudentIU dtoStudentIU);

}