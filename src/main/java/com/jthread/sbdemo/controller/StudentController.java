package com.jthread.sbdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jthread.sbdemo.entity.Student;
import com.jthread.sbdemo.service.StudentService;

@RestController
@RequestMapping("/sc")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/save")
	public Student saveStudent(@RequestBody Student student) {
		System.out.println("Hello.....");
		return studentService.saveStudent(student);
	}
	
	@GetMapping("/list")
	public List<Student> listStudent(){
		return  studentService.listStudent();
	}
	
	@GetMapping("/get/{id}")
	public Student getStudentById(@PathVariable("id") long id) {
		return studentService.getStudentById(id);
	}
	
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable("id") long id, @RequestBody Student student) {
		return studentService.updateStudent(id, student);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable("id") long id) {
		 studentService.deleteStudent(id);
		 return "Deleted Successfully";
	}
	@GetMapping("/getByName/{name}")
	public List<Student> getStudentByName(@PathVariable("name") String name) {
		return studentService.getStudentByName(name);
	}
	
	@GetMapping("/getByNameAndAge/{name}/{age}")
	public Student getStudentByNameAndAge(@PathVariable("name") String name, @PathVariable("age") int age) {
		return studentService.getStudentByNameAndAge(name, age);
	}
	
    @GetMapping("/employees")
    public Page<Student> getStudentsPage( @RequestParam(name="page" ,defaultValue = "0") int page,
                                          @RequestParam(name="size" ,defaultValue = "5") int size) {
        return studentService.getStudentsPage(page, size);
    }
    
    

    @GetMapping("/empsort")
    public Page<Student> getStudentsPage
        (@RequestParam(name = "page", defaultValue = "0") int page,
         @RequestParam(name = "size", defaultValue = "5") int size,
         @RequestParam(name = "sortBy", defaultValue = "name") String sortBy,
         @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) {
        return studentService.getStudentsPage(page, size, sortBy, sortDir);
    }
    

}
