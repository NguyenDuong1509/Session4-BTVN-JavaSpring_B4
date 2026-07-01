package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Course;
import ra.demo.coursemanagement.model.entity.CourseStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();
    private long idCounter = 103;

    public CourseRepository() {
        courses.add(new Course(101L, "Lập trình Java", CourseStatus.ACTIVE, 1L));
        courses.add(new Course(102L, "Cơ sở dữ liệu", CourseStatus.ACTIVE, 2L));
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
        existing.setInstructorId(updatedCourse.getInstructorId());
        return existing;
    }

    public void deleteById(Long id) {
        Course existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courses.remove(existing);
    }
}
