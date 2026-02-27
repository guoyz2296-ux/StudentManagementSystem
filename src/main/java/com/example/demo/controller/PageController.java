package com.example.demo.controller;

import com.example.demo.service.StudentService;
import com.example.demo.entity.Student;
import jakarta.validation.Valid;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.naming.Binding;
import java.util.List;

@Controller
public class PageController {
    @Autowired
    private StudentService studentService;


    @GetMapping("/delete")
    @ResponseBody
    public String delete(Integer id) {

        studentService.deleteStudent(id);
        return "success";
    }

    @GetMapping("/view")
    public String viewPage(Model model, HttpSession session,String kw) {
        // 检查 Session 里有没有存那个 "user"
        if (session.getAttribute("user") == null) {
            // 回登录页去！
            return "redirect:/login";
        }
        List<Student> list;
        if (kw != null && !kw.isEmpty()) {
            list = studentService.searchByNameOrPhone(kw); // 去调用刚才写的模糊查询
        } else {
            list = studentService.getAllStudents();
        }
        model.addAttribute("students", list);
        model.addAttribute("kw", kw);
        return "index";
    }

    @PostMapping("/addFromWeb")
    @ResponseBody
    public String add(@Valid Student s, BindingResult result) {
        if (result.hasErrors()) {
            return result.getFieldError().getDefaultMessage();
        }
        try {
            studentService.saveStudent(s);
            return "success";      // 加完后跳回列表页
        }
        catch (Exception e) {
            return "error";
        }
    }

    @PostMapping("/updateStudent")
    @ResponseBody
    public String update(@Valid Student student, BindingResult result){
        if (result.hasErrors()) {
            return result.getFieldError().getDefaultMessage();
        }

        try {
            studentService.saveStudent(student);
            return "success";
        }
        catch (Exception e) {
            return "error";
        }
    }
}


