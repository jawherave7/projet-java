package isgb.lig.miniprojet.Controller;


import java.util.List;

import isgb.lig.miniprojet.Model.Course;
import isgb.lig.miniprojet.Model.Instructor;
import isgb.lig.miniprojet.Model.School;
import isgb.lig.miniprojet.Model.Student;
import isgb.lig.miniprojet.Service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/school")
public class TestSchoolController {

    @Autowired
    private SchoolService schoolService;

    @PostMapping("/addSchool")
    public School addSchool(@RequestBody School school) {
        return schoolService.createSchool(school);
    }

    @GetMapping("/getSchool/{idSchool}")
    public School getSchool(@PathVariable Integer idSchool) {
        return schoolService.getSchoolById(idSchool);
    }

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return schoolService.createStudent(student);
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return schoolService.getAllStudents();
    }

    @PostMapping("/addInstructor")
    public Instructor addInstructor(@RequestBody Instructor instructor) {
        return schoolService.createInstructor(instructor);
    }

    @GetMapping("/instructors/{name}")
    public List<Instructor> getInstructorsByName(@PathVariable String name) {
        return schoolService.getInstructorsByName(name);
    }

    @GetMapping("/instructor/{idInstructor}")
    public Instructor getInstructor(@PathVariable Integer idInstructor) {
        return schoolService.getInstructorById(idInstructor);
    }

    @GetMapping("/course/{idCourse}")
    public Course getCourse(@PathVariable Integer idCourse) {
        return schoolService.getCourseById(idCourse);
    }

    @GetMapping("/instructor/{idInstructor}/courses")
    public List<Course> getCoursesByInstructor(@PathVariable Integer idInstructor) {
        return schoolService.getCoursesByInstructorId(idInstructor);
    }

    @PostMapping("/instructor/{idInstructor}/addCourse")
    public Instructor addCourseToInstructor(@PathVariable Integer idInstructor, @RequestBody Course course) {
        return schoolService.addCourseToInstructor(idInstructor, course);
    }
}
