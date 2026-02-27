package com.example.demo.controller;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import com.example.demo.entity.Student;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    //GET请求写法
    private StudentRepository studentRepository;
    @GetMapping ("/hello")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }
//    @GetMapping ("/add")
//    public  String addStudent(String name, Integer age, String phone) {
//        Student s = new Student();
//
//        s.setName(name);
//        s.setAge(age);
//        s.setPhone(phone);
//
//        studentRepository.save(s);
//
//        return "添加成功！ 名字是：" + name + " 电话是：" + phone;
//    }
//
//    @GetMapping ("/delete")
//    public String deleteId (Integer id) {
//        studentRepository.deleteById(id);
//        return "删除ID为： " + id + "!";
//    }


    //POST请求写法
    @PostMapping ("/add")
    public String addStudent ( @Valid @RequestBody Student s) {
        studentService.saveStudent(s);
        return "校验通过，添加成功！";
    }





}
