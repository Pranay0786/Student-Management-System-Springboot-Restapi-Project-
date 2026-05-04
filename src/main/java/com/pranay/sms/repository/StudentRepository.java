package com.pranay.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranay.sms.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}