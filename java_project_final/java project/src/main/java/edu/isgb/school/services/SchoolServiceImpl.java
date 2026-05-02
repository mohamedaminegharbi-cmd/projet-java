package edu.isgb.school.services;

import edu.isgb.school.entities.*;
import edu.isgb.school.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
public class SchoolServiceImpl implements SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public School createSchool(School school) {

        if (school.getDepartments() != null) {
            school.getDepartments().forEach(dept -> dept.setSchool(school));
        }
        if (school.getStudents() != null) {
            school.getStudents().forEach(s -> s.setSchool(school));
        }
        if (school.getInstructors() != null) {
            school.getInstructors().forEach(i -> i.setSchool(school));
        }

        return schoolRepository.save(school);
    }

    @Override
    public School getSchoolById(Integer id) {
        // findById retourne un Optional, orElseThrow lance une exception si non trouvé
        return schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School non trouvée avec l'id : " + id));
    }

    @Override
    public Student createStudent(Student student, Integer schoolId) {
        School school = getSchoolById(schoolId);
        student.setSchool(school);
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Instructor createInstructor(Instructor instructor, Integer schoolId) {
        School school = getSchoolById(schoolId);
        instructor.setSchool(school);
        return instructorRepository.save(instructor);
    }

    @Override
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByNameContaining(name);
    }

    @Override
    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor non trouvé avec l'id : " + id));
    }

    @Override
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course non trouvé avec l'id : " + id));
    }

    @Override
    public List<Course> getCoursesByInstructorId(Integer instructorId) {
        Instructor instructor = getInstructorById(instructorId);
        return instructor.getCourses();
    }

    // -------------------------------------------------------
    // j. Ajouter un nouveau Course à un Instructor existant
    // -------------------------------------------------------
    @Override
    public Instructor addCourseToInstructor(Integer instructorId, Course course) {
        Instructor instructor = getInstructorById(instructorId);

        // On initialise la liste si elle est null
        if (instructor.getCourses() == null) {
            instructor.setCourses(new ArrayList<>());
        }

        // On sauvegarde d'abord le cours
        Course savedCourse = courseRepository.save(course);

        // On ajoute le cours à l'instructeur
        instructor.getCourses().add(savedCourse);

        return instructorRepository.save(instructor);
    }
}
