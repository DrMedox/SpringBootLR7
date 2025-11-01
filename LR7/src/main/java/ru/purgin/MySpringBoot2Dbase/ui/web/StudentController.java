package ru.purgin.MySpringBoot2Dbase.ui.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.purgin.MySpringBoot2Dbase.ui.model.Student;
import ru.purgin.MySpringBoot2Dbase.ui.service.StudentService;

import jakarta.validation.Valid;
import java.util.List;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // список
    @GetMapping({"/", "/list"})
    public String list(Model model) {
        List<Student> all = service.findAll();
        model.addAttribute("students", all);
        return "list-students";
    }

    // страница добавления
    @GetMapping("/showAddForm")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student-form";
    }

    // страница редактирования
    @GetMapping("/showUpdateForm")
    public String showUpdateForm(@RequestParam("studentId") Long id, Model model) {
        model.addAttribute("student", service.findById(id));
        return "add-student-form";
    }

    // сохранение
    @PostMapping("/saveStudent")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-student-form";
        }
        if (student.getId() == null) {
            service.save(student);
        } else {
            service.update(student);
        }
        return "redirect:/list";
    }

    // удаление
    @GetMapping("/deleteStudent")
    public String deleteStudent(@RequestParam("studentId") Long id) {
        service.deleteById(id);
        return "redirect:/list";
    }
}
