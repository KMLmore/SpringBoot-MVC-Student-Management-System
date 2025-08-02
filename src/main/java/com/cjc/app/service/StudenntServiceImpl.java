package com.cjc.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Student;
import com.cjc.app.repository.StudentRepository;

@Service
public class StudenntServiceImpl implements StudentService {
	@Autowired
	private StudentRepository studentrepository;

	@Override
	public void saveStudent(Student student) 
	{
		System.out.println("in service layer..."+student);
		studentrepository.save(student);
	}

	@Override
	public List<Student> getStudents() 
	{
		List<Student> list = studentrepository.findAll();
		return list;
	}
	
	

}
