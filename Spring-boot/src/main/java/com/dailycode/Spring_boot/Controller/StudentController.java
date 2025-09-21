package com.dailycode.Spring_boot.Controller;

import com.dailycode.Spring_boot.Model.StudentModel;
import com.dailycode.Spring_boot.Services.StudentServices;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentServices studentServices;

    @PostMapping("/insert")
    public String insertvalues(@RequestBody StudentModel studentModel) {
          studentServices.insertvalue(studentModel);
          return "success Insert the values";
    }

    @GetMapping("/get")
    public ResponseEntity<List<StudentModel>>selectStudent(){
        List<StudentModel>studentModels=studentServices.selectStudent();
        if (studentModels.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentModels);
    }

    @GetMapping("/getid/{id}")
    public ResponseEntity<StudentModel> SelectStudentByid(@PathVariable("id") int particularid ){
        StudentModel studentModel= studentServices.selectStudentparticularid(particularid);
        if (studentModel==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentModel);
    }
    @DeleteMapping("/dele/{id}")
    public  String deleteStudentByid(@PathVariable int particularid ){
        studentServices.deleteParticlarid(particularid);
        return  "successfull Delete";
    }
    @DeleteMapping("/delet")
    public  String deleteStudentById(StudentModel studentModel){
        studentServices.deletevale(studentModel);
        return  "successfull Delete";
    }
    @PutMapping("update/{id}")
    public  String  updatevalue(@PathVariable int id ,@RequestBody StudentModel studentModel){
        studentServices.updatevalue(id,studentModel);
        return "successfull Update";
    }
}

