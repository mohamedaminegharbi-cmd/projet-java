package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "t_student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_Student")
    private Integer idStudent;

    @Column(name = "cl_name_school")
    private String name;

    @Column(name = "cl_birthdate")
    private Date birthDate;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "address_PK_ADDRESS")
    private Address address;

    @ManyToOne
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;

    public Student() {}

    public Student(Integer idStudent, String name, Date birthDate, Address address, School school) {
        this.idStudent = idStudent;
        this.name = name;
        this.birthDate = birthDate;
        this.address = address;
        this.school = school;
    }

    public Integer getIdStudent() { return idStudent; }
    public void setIdStudent(Integer idStudent) { this.idStudent = idStudent; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public School getSchool() { return school; }
    public void setSchool(School school) { this.school = school; }
}
