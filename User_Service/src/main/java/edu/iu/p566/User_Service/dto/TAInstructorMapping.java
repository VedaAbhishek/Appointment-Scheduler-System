package edu.iu.p566.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TAInstructorMapping {
    private Long taId;
    private Long instructorId;
}