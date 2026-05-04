package com.pranay.sms.controller;

import com.pranay.sms.service.StudentService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pranay.sms.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController 
{
	@Autowired
	StudentService service;
	@PostMapping
	public Student addStudent(@RequestBody Student student)
	{
		return service.addStudent(student);
	}
	@GetMapping
	public List<Student> getAllStudents()
	{
		return service.getAllStudents();
	}
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable int id)
	{
		return service.getStudentById(id);
	}
	@DeleteMapping("/{id}")
	public List<Student> deleteStudent(@PathVariable int id)
	{
		return service.deleteStudent(id);	    
	}
	@DeleteMapping
	public String deleteAllStudents()
	{
		return service.deleteAllStudents();
	}
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable int id,@RequestBody Student std)
	{
		return service.updateStudent(id, std);
	}
	@PatchMapping("/{id}")
	public Student updStu(@PathVariable int id,@RequestBody Student std)
	{
		return service.updatePartialStudent(id, std);
	}
}
