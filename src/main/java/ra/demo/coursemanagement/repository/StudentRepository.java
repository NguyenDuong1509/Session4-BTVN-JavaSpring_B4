package ra.demo.coursemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
