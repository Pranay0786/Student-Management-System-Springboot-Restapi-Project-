package com.pranay.sms.service;
import java.util.List;
import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranay.sms.model.Student;
import com.pranay.sms.repository.StudentRepository;

@Service
public class StudentService
{
	@Autowired
	private StudentRepository repo;
	
	//Add Student
	public Student addStudent(Student student)
	{
		return repo.save(student);
	}
	
	//Get All students
	public List<Student> getAllStudents()
	{
		return repo.findAll();
	}
	
	//Get Student By ID
	public Student getStudentById(int id)
	{
		return repo.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+id));
	}
	
	//Update Student(PUT - full update)
	public Student updateStudent(int id,Student updStudent)
	{
		Student existingStudent = repo.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+ id));
		existingStudent.setName(updStudent.getName());
		existingStudent.setMarks(updStudent.getMarks());
		return repo.save(existingStudent);
	}
	
	//Partial Update(PATCH)
	public Student updatePartialStudent(int id,Student std)
	{
		Student existingStudent = repo.findById(id).orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
		if(std.getName()!=null)
		{
			existingStudent.setName(std.getName());
		}
		if(std.getMarks()!=0)
		{
			existingStudent.setMarks(std.getMarks());
		}
		return repo.save(existingStudent);
	}
	
	//Delete Student
	public List<Student> deleteStudent(int id)
	{
		if(!repo.existsById(id))
		{
			throw new RuntimeErrorException(null, "Student not found with id: " + id);
		}
		repo.deleteById(id);
		return getAllStudents();
	}
	//Delete Student
	public String deleteAllStudents()
	{
		repo.deleteAll();
		return "All students delete Successfully";
	}
}