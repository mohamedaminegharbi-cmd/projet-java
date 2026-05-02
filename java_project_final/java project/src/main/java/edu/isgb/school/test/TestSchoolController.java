package edu.isgb.school.test;

import edu.isgb.school.entities.*;
import edu.isgb.school.services.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/school")
public class TestSchoolController {

    @Autowired
    private SchoolService schoolService;

    @PostMapping
    public School createSchool(@RequestBody School school) {
        return schoolService.createSchool(school);
    }

    @GetMapping("/{id}")
    public School getSchool(@PathVariable Integer id) {
        return schoolService.getSchoolById(id);
    }

    @PostMapping("/{schoolId}/students")
    public Student addStudent(@PathVariable Integer schoolId, @RequestBody Student student) {
        return schoolService.createStudent(student, schoolId);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return schoolService.getAllStudents();
    }

    @PostMapping("/{schoolId}/instructors")
    public Instructor addInstructor(@PathVariable Integer schoolId, @RequestBody Instructor instructor) {
        return schoolService.createInstructor(instructor, schoolId);
    }

    @GetMapping("/instructors/search")
    public List<Instructor> findInstructors(@RequestParam String name) {
        return schoolService.getInstructorsByName(name);
    }

    @PostMapping("/instructors/{id}/courses")
    public Instructor addCourse(@PathVariable Integer id, @RequestBody Course course) {
        return schoolService.addCourseToInstructor(id, course);
    }
}