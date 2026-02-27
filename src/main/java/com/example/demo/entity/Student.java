package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")

public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank (message = "名字不能为空")
    @Size (min = 2, max = 10, message = "名字必须在2-10个字之间")
    private String name;

    @Min(value = 1, message = "年龄太小啦")
    @Max(value = 120, message = "您长寿的过头了")
    private Integer age;

    @Pattern(regexp = "^\\d{11}$", message = "手机号必须为11位")
    private String phone;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
