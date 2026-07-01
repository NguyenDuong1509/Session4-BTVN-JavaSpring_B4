package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InstructorInMemoryRepository {
    private final List<Instructor> instructors = new ArrayList<>();
    private long idCounter = 3;

    public InstructorInMemoryRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "nva@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "ttb@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(Long id) {
        return instructors.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(idCounter++);
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor updatedInstructor) {
        Instructor existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        existing.setName(updatedInstructor.getName());
        existing.setEmail(updatedInstructor.getEmail());
        return existing;
    }

    public void deleteById(Long id) {
        Instructor existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
        instructors.remove(existing);
    }
}
