package edu.iu.p566.User_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentInstructorMappingRequest {
    private Long studentId;
    private Long instructorId;
    private String status;

    public Long getStudentId() {
        return studentId;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public String getStatus() {
        return status;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
