package com.dailycode.Spring_boot.Services;

import com.dailycode.Spring_boot.Model.StudentModel;

import java.util.List;

public interface  StudentServices {
    public StudentModel insertvalue(StudentModel studentModel);

    public List<StudentModel> selectStudent();

    public StudentModel selectStudentparticularid(int particularid);

    public String deleteParticlarid(int particularid);

    void updatevalue(int id, StudentModel studentModel);

    void deletevale(StudentModel studentModel);
}


