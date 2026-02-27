package com.example.demo.service;

import com.example.demo.repository.StudentRepository;
import com.example.demo.entity.Student;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import  java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    @Autowired
    private StudentRepository studentRepository;
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional
    public void deleteStudent(Integer id) {
        log.info("正在执行删除操作，目标学生id{}", id);
        try {
            studentRepository.deleteById(id);
            log.info("删除成功");
        }
        catch (Exception e) {
            log.error("删除失败！");
        }
    }

    public void saveStudent (Student s) {
        if (s.getAge() > 0) {
            studentRepository.save(s);
        }
    }

    public List<Student> searchByNameOrPhone(String key) {
        // 调用我们刚才在 Repository 里定义的那个模糊查询方法
        return studentRepository.findByNameContainingOrPhoneContaining(key, key);
    }



}
