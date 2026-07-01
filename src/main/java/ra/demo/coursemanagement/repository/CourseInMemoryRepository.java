package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Course;
import ra.demo.coursemanagement.model.entity.CourseStatus;
import ra.demo.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseInMemoryRepository {
    private final List<Course> courses = new ArrayList<>();
    private long idCounter = 103;

    public CourseInMemoryRepository() {
        courses.add(new Course(101L, "Lập trình Java", CourseStatus.ACTIVE,
                new Instructor(1L, "Nguyen Van A", "nva@example.com")));
        courses.add(new Course(102L, "Cơ sở dữ liệu", CourseStatus.ACTIVE,
                new Instructor(2L, "Tran Thi B", "ttb@example.com")));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Course create(Course course) {
        course.setId(idCounter++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course updatedCourse) {
        Course existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existing.setTitle(updatedCourse.getTitle());
        existing.setStatus(updatedCourse.getStatus());
        existing.setInstructor(updatedCourse.getInstructor());
        return existing;
    }

    public void deleteById(Long id) {
        Course existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courses.remove(existing);
    }
}
