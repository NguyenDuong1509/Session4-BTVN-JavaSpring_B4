package ra.demo.coursemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.coursemanagement.exception.ResourceNotFoundException;
import ra.demo.coursemanagement.model.entity.StudentEnrollment;
import ra.demo.coursemanagement.repository.StudentEnrollmentRepository;

import java.util.List;

@Service
public class EnrollmentService {
    private final StudentEnrollmentRepository enrollmentRepository;

    @Autowired
    public EnrollmentService(StudentEnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<StudentEnrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public StudentEnrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
    }

    public StudentEnrollment createEnrollment(StudentEnrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public StudentEnrollment updateEnrollment(Long id, StudentEnrollment enrollment) {
        StudentEnrollment existing = getEnrollmentById(id);
        existing.setStudent(enrollment.getStudent());
        existing.setCourse(enrollment.getCourse());
        return enrollmentRepository.save(existing);
    }

    public StudentEnrollment deleteEnrollmentById(Long id) {
        StudentEnrollment existing = getEnrollmentById(id);
        enrollmentRepository.deleteById(id);
        return existing;
    }
}
