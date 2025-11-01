package ru.purgin.MySpringBoot2Dbase.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 30, nullable = false)
    private String name;

    @Column(name = "surname", length = 30, nullable = false)
    private String surname;

    @Column(name = "faculty", length = 50, nullable = false)
    private String faculty;

    @Column(name = "age", nullable = false)
    private Integer age;

    public Student() {}

    public Student(Long id, String name, String surname, String faculty, Integer age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.faculty = faculty;
        this.age = age;
    }

    // getters/setters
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
