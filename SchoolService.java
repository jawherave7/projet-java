package isgb.lig.miniprojet.Service;




import java.util.ArrayList;
import java.util.List;

import isgb.lig.miniprojet.Model.*;
import isgb.lig.miniprojet.Repostry.CourseRepostry;
import isgb.lig.miniprojet.Repostry.InstructorRepostry;
import isgb.lig.miniprojet.Repostry.SchoolRepostry;
import isgb.lig.miniprojet.Repostry.StudentRepostry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class SchoolService {

    @Autowired
    private SchoolRepostry schoolRepository;

    @Autowired
    private StudentRepostry studentRepository;

    @Autowired
    private InstructorRepostry instructorRepository;

    @Autowired
    private CourseRepostry courseRepository;

    public School createSchool(School school) {

        if (school.getDepartments() != null) {
            for (Department department : school.getDepartments()) {
                department.setSchool(school);
            }
        }

        if (school.getStudents() != null) {
            for (Student student : school.getStudents()) {
                student.setSchool(school);
            }
        }

        if (school.getInstructors() != null) {
            for (Instructor instructor : school.getInstructors()) {
                instructor.setSchool(school);
            }
        }

        return schoolRepository.save(school);
    }

    public School getSchoolById(Integer idSchool) {
        return schoolRepository.findById(idSchool).orElse(null);
    }

    public Student createStudent(Student student) {

        if (student.getSchool() != null && student.getSchool().getIdSchool() != null) {
            School school = schoolRepository.findById(student.getSchool().getIdSchool()).orElse(null);
            student.setSchool(school);
        }

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Instructor createInstructor(Instructor instructor) {

        if (instructor.getCourses() != null) {
            for (Course course : instructor.getCourses()) {
                if (course.getInstructors() == null) {
                    course.setInstructors(new ArrayList<Instructor>());
                }
                course.getInstructors().add(instructor);
            }
        }

        return instructorRepository.save(instructor);
    }

    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByName(name);
    }

    public Instructor getInstructorById(Integer idInstructor) {
        return instructorRepository.findById(idInstructor).orElse(null);
    }

    public Course getCourseById(Integer idCourse) {
        return courseRepository.findById(idCourse).orElse(null);
    }

    public List<Course> getCoursesByInstructorId(Integer idInstructor) {

        Instructor instructor = instructorRepository.findById(idInstructor).orElse(null);

        if (instructor != null) {
            return instructor.getCourses();
        }

        return null;
    }

    public Instructor addCourseToInstructor(Integer idInstructor, Course course) {

        Instructor instructor = instructorRepository.findById(idInstructor).orElse(null);

        if (instructor != null) {

            if (instructor.getCourses() == null) {
                instructor.setCourses(new ArrayList<Course>());
            }

            instructor.getCourses().add(course);

            return instructorRepository.save(instructor);
        }

        return null;
    }
}