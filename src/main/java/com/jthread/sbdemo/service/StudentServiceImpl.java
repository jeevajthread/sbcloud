package com.jthread.sbdemo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jthread.sbdemo.entity.Student;
import com.jthread.sbdemo.exception.ResourceNotFoundException;
import com.jthread.sbdemo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepository.save(student);
	}

	@Override
	public List<Student> listStudent() {
		
		return studentRepository.findAll();
	}
	 @Override
	    public Page<Student> getStudentsPage(int page, int size) {
	        return studentRepository.findAll(PageRequest.of(page, size));
	    }
	 
	 @Override
	 public Page<Student> getStudentsPage(int page, int size, String sortBy, String sortDir) {
	     Sort sort = sortDir.equalsIgnoreCase("asc") ?
	             Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	     
	     return studentRepository.findAll(PageRequest.of(page, size, sort));
	 }

	@Override
	public Student getStudentById(long id) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			return optContainer.get();
		}
		throw new ResourceNotFoundException("student not found with id :"+id);
	}

	@Override
	public Student updateStudent(long id, Student student) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			Student dbStudent = optContainer.get();
			dbStudent.setName(student.getName());
			dbStudent.setAge(student.getAge());
			return studentRepository.save(dbStudent);
		}
		throw new ResourceNotFoundException("student not found with id :"+id);
	}

	@Override
	public void deleteStudent(long id) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			studentRepository.deleteById(id);
		}else {
		throw new ResourceNotFoundException("student not found with id :"+id);
		}
	}

	@Override
	public List<Student> getStudentByName(String name) {
		return studentRepository.findByName(name);
	}

	@Override
	public Student getStudentByNameAndAge(String name, int age) {
		return studentRepository.findByNameAndAge(name, age);
	}
	
   
    
   



}
