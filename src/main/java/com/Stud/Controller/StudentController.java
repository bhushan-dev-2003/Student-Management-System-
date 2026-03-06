package com.Stud.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Stud.Entity.Students;
import com.Stud.Service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/home")
    public String home() {
        return "Home";
    }

    @GetMapping("/students")
    public String GetAllStudent(Model model) {

        List<Students> getAllStudents = studentService.GetAllStudents();
        model.addAttribute("student", getAllStudents);

        return "students";
    }

    @GetMapping("/addStudent")
    public String CreateStudentForm(Model model) {

        Students students = new Students();
        model.addAttribute("std", students);

        return "addStudent";
    }

    @PostMapping("/students")
    public String createStudent(@ModelAttribute("std") Students student) {

        studentService.CreateStudent(student);

        return "redirect:/students";
    }
    
    @GetMapping("/students/edit/{id}")
    public String editStudentform(Model model,@PathVariable int id)
    {
    	
    	Students getStudentById = studentService.GetStudentById( id);
    	
    	model.addAttribute( "student", getStudentById);
    	
		return "updateForm";
    	
    }
    
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable("id") int id,@ModelAttribute("student") Students student)
    {
    	
    	Students getStudentById = studentService.GetStudentById(id);
    	
    	getStudentById.setFirstName( student.getFirstName());
    	getStudentById.setLastName(student.getLastName());
    	getStudentById.setEmail(student.getEmail());
    	
    	Students createStudent = studentService.CreateStudent(getStudentById);
		return "redirect:/students";
    	
    	
    }
    
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") int id,RedirectAttributes redirectAttributes)
    {
        studentService.DeleteById(id);
        redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");


        return "redirect:/students";
    }
    
    
    
    
    
    
    
    
    
}