package ra.demo.coursemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.coursemanagement.model.entity.StudentEnrollment;
import ra.demo.coursemanagement.model.response.ApiResponse;
import ra.demo.coursemanagement.service.EnrollmentService;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {
        List<StudentEnrollment> data = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy danh sách đăng ký thành công", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> getEnrollmentById(@PathVariable Long id) {
        StudentEnrollment enrollment = enrollmentService.getEnrollmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy thông tin thành công", enrollment));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createEnrollment(@RequestBody StudentEnrollment enrollment) {
        if (enrollment.getStudent() == null || enrollment.getCourse() == null) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không hợp lệ");
        }
        enrollmentService.createEnrollment(enrollment);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Thêm mới thành công", null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateEnrollment(@PathVariable Long id, @RequestBody StudentEnrollment enrollment) {
        if (enrollment.getStudent() == null || enrollment.getCourse() == null) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không hợp lệ");
        }
        enrollmentService.updateEnrollment(id, enrollment);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cập nhật thành công", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> deleteEnrollmentById(@PathVariable Long id) {
        StudentEnrollment deleted = enrollmentService.deleteEnrollmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Xóa thành công", deleted));
    }
}
