package com.dailycode.Spring_boot.Repository;

import com.dailycode.Spring_boot.Model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<StudentModel,Integer> {

}
