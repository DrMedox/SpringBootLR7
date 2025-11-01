package ru.purgin.MySpringBoot2Dbase.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "disciplines")
public class Discipline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;                         // <-- Integer id

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "semester")
    private Integer semester;

    @Column(name = "hours")
    private Integer hours;

    public Discipline() { }

    public Discipline(Integer id, String name, Integer semester, Integer hours) {
        this.id = id;
        this.name = name;
        this.semester = semester;
        this.hours = hours;
    }

    // === getters / setters ===
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }

    public Integer getHours() { return hours; }
    public void setHours(Integer hours) { this.hours = hours; }
}
