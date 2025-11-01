package ru.purgin.MySpringBoot2Dbase.ui.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 25)
    private String name;

    @NotBlank @Size(max = 25)
    private String surname;

    @NotBlank @Size(max = 20)
    private String faculty;

    @NotNull @Min(0) @Max(150)
    private Integer age;

    public Student() {}

    public Student(Long id, String name, String surname, String faculty, Integer age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.faculty = faculty;
        this.age = age;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
