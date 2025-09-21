package com.dailycode.Spring_boot.Services;


import com.dailycode.Spring_boot.Model.StudentModel;
import com.dailycode.Spring_boot.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class StudentServicesImplementation implements StudentServices {
    @Autowired
    private StudentRepo  studentRepo;

    @Override
    @Transactional
    public StudentModel insertvalue(StudentModel studentModel) {
        return  studentRepo.save(studentModel);
    }
    @Override
    public List<StudentModel> selectStudent() {
        return  studentRepo.findAll();
    }

    @Override
    public StudentModel selectStudentparticularid(int particularid) {
        return  studentRepo.getById(particularid);
    }

    @Override
    public String deleteParticlarid(int particularid) {
           studentRepo.deleteById(particularid);
           return null;
    }

    @Override
    public void updatevalue(int id, StudentModel studentModel) {
        StudentModel student=studentRepo.getById(id);
        student.setName(studentModel.getName());
        student.setDepartment(studentModel.getDepartment());
        student.setAge(studentModel.getAge());
        student.setEmail(studentModel.getEmail());
        String number=studentModel.getNumber();
        if(number.equals(10)){
            student.setNumber(number);
        }
        studentRepo.save(student);
    }

    @Override
    public void deletevale(StudentModel studentModel) {
        studentRepo.deleteAll();
    }


}
