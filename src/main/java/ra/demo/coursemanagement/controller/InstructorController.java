package ra.demo.coursemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.coursemanagement.model.entity.Instructor;
import ra.demo.coursemanagement.model.request.InstructorCreateRequest;
import ra.demo.coursemanagement.model.response.ApiResponse;
import ra.demo.coursemanagement.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {
        List<Instructor> data = instructorService.getAllInstructors();
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy danh sách giảng viên thành công", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.getInstructorById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy thông tin thành công", instructor));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createInstructor(@RequestBody InstructorCreateRequest request) {
        validateInstructorRequest(request);
        Instructor instructor = new Instructor();
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());
        instructorService.createInstructor(instructor);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Thêm mới thành công", null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateInstructor(@PathVariable Long id, @RequestBody InstructorCreateRequest request) {
        validateInstructorRequest(request);
        Instructor instructor = new Instructor();
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());
        instructorService.updateInstructor(id, instructor);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cập nhật thành công", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructorById(@PathVariable Long id) {
        Instructor deleted = instructorService.deleteInstructorById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Xóa thành công", deleted));
    }

    private void validateInstructorRequest(InstructorCreateRequest request) {
        if (request.getName() == null || request.getName().isBlank()
                || request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không hợp lệ");
        }
    }
}
