package in.sp.main.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import in.sp.main.entities.Student;
import in.sp.main.serviceimpl.ServiceImpl;
import in.sp.main.services.StudentService;

@Controller
public class MyController
{

    private final ServiceImpl serviceImpl;

	@Autowired
	private StudentService Service;

    MyController(ServiceImpl serviceImpl) {
        this.serviceImpl = serviceImpl;
    }
	
  	@RequestMapping
    @GetMapping("/home")
    public String home() {
        return "home";  // maps to home.html in templates folder
    }
  	
  	@GetMapping("/students")
  	public String getAllStudents(Model model) {
  		
  		model.addAttribute("students", Service.getAllStudents());
  		
  		return "students";
  	}
  	
  	@GetMapping("students/new")
  	public String createstudentform(Model model) {
  		Student student=new Student();
  		model.addAttribute("student", student);
  		return "create-student";
  	}
  	
  	@PostMapping("/students")
  	public String saveStudent(@ModelAttribute("student") Student student) {
  	Service.saveStudent(student);
  	
  	return "redirect:/students";
  	}
  	
  	@GetMapping("students/edit/{id}")
  	public String editStudentForm(@PathVariable int id, Model model) {
  		model.addAttribute("student", serviceImpl.getById(id));
  		return "edit_student";
  	}
  	
  	@PostMapping("/students/edit/{id}")
  	public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
  		Student existingStudent=Service.getById(id);
  		
  		existingStudent.setFirstName(student.getFirstName());
  		existingStudent.setLastName(student.getLastName());
  		existingStudent.setEmail(student.getEmail());
  		
  		Service.saveStudent(existingStudent);
  		
  		return "redirect:/students";
  	}
  	
  	@GetMapping("/students/{id}")
  	public String deleteById(@PathVariable int id) {
  		Service.deleteById(id);
  		
  		return "redirect:/students";
  	}
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
  	
}
