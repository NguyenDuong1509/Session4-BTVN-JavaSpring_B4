package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Course;
import ra.demo.coursemanagement.model.entity.Student;
import ra.demo.coursemanagement.model.entity.StudentEnrollment;
import ra.demo.coursemanagement.model.entity.CourseStatus;
import ra.demo.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentInMemoryRepository {
    private final List<StudentEnrollment> enrollments = new ArrayList<>();
    private long idCounter = 1003;

    public EnrollmentInMemoryRepository() {
        Student student1 = new Student(1001L, "Nguyen Van C", "nvc@example.com");
        Student student2 = new Student(1002L, "Tran Thi D", "ttd@example.com");
        Instructor instructor1 = new Instructor(1L, "Nguyen Van A", "nva@example.com");
        Instructor instructor2 = new Instructor(2L, "Tran Thi B", "ttb@example.com");

        Course course1 = new Course(101L, "Lập trình Java", CourseStatus.ACTIVE, instructor1);
        Course course2 = new Course(102L, "Cơ sở dữ liệu", CourseStatus.ACTIVE, instructor2);

        enrollments.add(new StudentEnrollment(1001L, student1, course1));
        enrollments.add(new StudentEnrollment(1002L, student2, course2));
    }

    public List<StudentEnrollment> findAll() {
        return enrollments;
    }

    public Optional<StudentEnrollment> findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public StudentEnrollment create(StudentEnrollment enrollment) {
        enrollment.setId(idCounter++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public StudentEnrollment update(Long id, StudentEnrollment updatedEnrollment) {
        StudentEnrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        existing.setStudent(updatedEnrollment.getStudent());
        existing.setCourse(updatedEnrollment.getCourse());
        return existing;
    }

    public void deleteById(Long id) {
        StudentEnrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollments.remove(existing);
    }
}
