package com.alpha.cruddemo.cruddemo.dao;

import com.alpha.cruddemo.cruddemo.entity.Instructor;
import com.alpha.cruddemo.cruddemo.entity.InstructorDetail;
import org.springframework.stereotype.Repository;


public interface AppDAO {
    Instructor findInstructorById(int theID);
    void save(Instructor theInstructor );
    void deleteInstructorById(int theId);
    InstructorDetail findInstructorDetailById(int theId);
    void deleteInstructorDetailById(int theId);
}
