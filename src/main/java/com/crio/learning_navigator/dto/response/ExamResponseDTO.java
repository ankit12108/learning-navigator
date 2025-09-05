package com.crio.learning_navigator.dto.response;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;


@Data
@Builder
public class ExamResponseDTO {

    private Integer id;
    private String examName;
}
