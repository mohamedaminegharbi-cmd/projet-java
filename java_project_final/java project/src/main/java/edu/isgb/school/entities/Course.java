package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "t_course")
public class Course {

    @lombok.Setter
    @Enumerated(EnumType.STRING)
    private Status status;

    public Status getStatus() { return status; }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_course")
    private Integer idCourse;

    @Column(name = "name_course")
    private String name;

    @ManyToMany(mappedBy = "courses")
    @JsonIgnore
    private List<Instructor> instructors;

    public Course() {}

    public Course(Integer idCourse, String name, List<Instructor> instructors) {
        this.idCourse = idCourse;
        this.name = name;
        this.instructors = instructors;
    }

    public Integer getIdCourse() { return idCourse; }
    public void setIdCourse(Integer idCourse) { this.idCourse = idCourse; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
}
