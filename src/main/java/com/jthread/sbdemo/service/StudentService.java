package com.jthread.sbdemo.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.jthread.sbdemo.entity.Student;

public interface StudentService {
	
	public Student saveStudent(Student student);
	
	
	public Student getStudentById(long id);
	public Student updateStudent(long id,Student student);
    public void deleteStudent(long id);
    public List<Student>  getStudentByName(String name);
    public Student getStudentByNameAndAge(String name,int age);
    
    //Retrieves the complete list of all students
     public List<Student> listStudent();
    
     //Retrieves a paginated list of students based on the provided page number and page size.
     public Page<Student> getStudentsPage(int page, int size);
    
     //Retrieves a paginated and sorted list of students.
     public Page<Student> getStudentsPage(int page, int size, String sortBy, String sortDir);
}
