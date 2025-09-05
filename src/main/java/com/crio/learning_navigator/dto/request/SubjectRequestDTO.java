package com.crio.learning_navigator.dto.request;



import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.stereotype.Component;


@Data
public class SubjectRequestDTO {

    @NotNull
    @NotEmpty
    private String subjectName;
}
