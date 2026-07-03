package ra.demo.coursemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.coursemanagement.model.request.EnrollmentCreateRequest;
import ra.demo.coursemanagement.model.response.ApiResponse;
import ra.demo.coursemanagement.service.StudentEnrollmentService;

@RestController
@RequestMapping("/api/students-enrollments")
public class StudentEnrollmentController {
    private final StudentEnrollmentService enrollmentService;

    @Autowired
    public StudentEnrollmentController(StudentEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(@RequestBody EnrollmentCreateRequest request) {
        if (request.getStudentId() == null || request.getCourseId() == null) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không hợp lệ");
        }

        enrollmentService.enrollStudent(request.getStudentId(), request.getCourseId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Gán sinh viên vào khóa học thành công", null));
    }
}
