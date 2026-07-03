package ra.demo.coursemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.coursemanagement.exception.ResourceNotFoundException;
import ra.demo.coursemanagement.model.entity.Course;
import ra.demo.coursemanagement.model.entity.Student;
import ra.demo.coursemanagement.model.entity.StudentEnrollment;
import ra.demo.coursemanagement.repository.CourseRepository;
import ra.demo.coursemanagement.repository.StudentEnrollmentRepository;
import ra.demo.coursemanagement.repository.StudentRepository;

@Service
public class StudentEnrollmentService {
    private final StudentEnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentEnrollmentService(StudentEnrollmentRepository enrollmentRepository,
                                    StudentRepository studentRepository,
                                    CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public StudentEnrollment enrollStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return enrollmentRepository.save(enrollment);
    }
}
