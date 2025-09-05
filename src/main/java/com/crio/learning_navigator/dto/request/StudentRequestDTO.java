package com.crio.learning_navigator.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class StudentRequestDTO {

    @NotBlank(message = "Student name must not be blank")
    private String name;
}
