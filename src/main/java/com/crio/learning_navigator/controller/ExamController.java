package com.crio.learning_navigator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.crio.learning_navigator.dto.response.ExamResponseDTO;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.service.ExamService;

@RestController
public class ExamController {

    @Autowired
    private ExamService examService;

    @GetMapping("/exams/{exam_id}")
    public ResponseEntity<Exam> getExamById(@PathVariable("exam_id") Integer id){
        try {
            Exam exam = examService.findExamById(id);
            return new ResponseEntity<>(exam,HttpStatus.OK);
        }catch (Exception e){
            throw new RuntimeException("not a valid ID");
        }

    }

    @GetMapping("/exams")
    public ResponseEntity<List<Exam>> getAllExam(){
        try {
            List<Exam> exams = examService.getAllExam();
            return new ResponseEntity<>(exams,HttpStatus.OK);
        }catch (Exception e){
            throw new RuntimeException("not A valid parameter");
        }

    }

    @PostMapping("/exams/subjects/{subject_id}")
    public ResponseEntity<ExamResponseDTO> create (@PathVariable("subject_id") Integer subjectId)
    {
        ExamResponseDTO examResponseDTO = examService.register(subjectId);
        return new ResponseEntity<>(examResponseDTO, HttpStatus.CREATED);
    }

}
