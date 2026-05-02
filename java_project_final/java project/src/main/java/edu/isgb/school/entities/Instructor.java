package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "t_instructor")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_Instructor")
    private Integer idInstructor;

    @Column(name = "name_Instructor")
    private String name;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "t_instructor_t_course",
        joinColumns = @JoinColumn(name = "t_instructor_pk_Instructor"),
        inverseJoinColumns = @JoinColumn(name = "courses_pk_course")
    )
    private List<Course> courses;

    @ManyToOne
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;

    public Instructor() {}

    public Instructor(Integer idInstructor, String name, List<Course> courses, School school) {
        this.idInstructor = idInstructor;
        this.name = name;
        this.courses = courses;
        this.school = school;
    }

    public Integer getIdInstructor() { return idInstructor; }
    public void setIdInstructor(Integer idInstructor) { this.idInstructor = idInstructor; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    public School getSchool() { return school; }
    public void setSchool(School school) { this.school = school; }
}
