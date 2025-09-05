package com.crio.learning_navigator.entity;



import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class Exam {

    @Id
    @JsonProperty("id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer exam_id;

    @OneToOne
    private Subject subject;

    private String examName;

    @ManyToMany(mappedBy = "exams")
    @JsonBackReference
    private List<Student> studentList = new ArrayList<>();

}
