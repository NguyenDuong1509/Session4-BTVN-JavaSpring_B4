package ra.demo.coursemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.coursemanagement.model.entity.Student;
import ra.demo.coursemanagement.model.request.StudentCreateRequest;
import ra.demo.coursemanagement.model.response.ApiResponse;
import ra.demo.coursemanagement.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        List<Student> data = studentService.getAllStudents();
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy danh sách sinh viên thành công", data));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(@RequestBody StudentCreateRequest request) {
        validateStudentRequest(request);

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Sinh viên tạo mới thành công", null));
    }

    private void validateStudentRequest(StudentCreateRequest request) {
        if (request.getName() == null || request.getName().isBlank()
                || request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không hợp lệ");
        }
    }
}
