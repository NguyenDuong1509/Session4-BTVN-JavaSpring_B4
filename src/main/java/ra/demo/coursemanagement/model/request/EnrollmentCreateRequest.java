package ra.demo.coursemanagement.model.request;

public class EnrollmentCreateRequest {
    private Long studentId;
    private Long courseId;

    public EnrollmentCreateRequest() {
    }

    public EnrollmentCreateRequest(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
