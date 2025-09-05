package com.crio.learning_navigator.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.crio.learning_navigator.dto.request.StudentRequestDTO;
import com.crio.learning_navigator.entity.Student;
import com.crio.learning_navigator.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getAlStudents(){
        try {
            List<Student> studentList = studentService.getAllStudents();
            return new ResponseEntity<>(studentList,HttpStatus.OK);
        }catch (Exception ex){
            throw new RuntimeException(ex.getMessage());
        }
    }


    @GetMapping("/{student_id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("student_id") Integer id){
        try{
            Student student = studentService.findStdById(id);
            return new ResponseEntity<>(student,HttpStatus.OK);
        }catch (Exception ex){
            throw new RuntimeException(ex.getMessage());
        }
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody StudentRequestDTO requestDTO)
    {
        try
        {
            Student student = studentService.register(requestDTO.getName());
            if(student != null)
            {
                return new ResponseEntity<>(student,HttpStatus.CREATED);
            }
            else
            {
                return new ResponseEntity<>("Error while register student", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        catch (Exception exception)
        {
            return new ResponseEntity<>("Error while register student", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{student_id}/subjects/{subject_id}")
    public ResponseEntity<Student> enrollSubject(
            @PathVariable("student_id") Integer studentId,
            @PathVariable("subject_id") Integer subjectId) {
    
        Student subject = studentService.enrollStudentStd(studentId, subjectId);
        return new ResponseEntity<>(subject, HttpStatus.OK);
    }
    

    @PostMapping("/{student_id}/exams/{exam_id}")
    public ResponseEntity<Student> enrollExam(@PathVariable("student_id") Integer id,
                                          @PathVariable("exam_id") Integer eId)
    {
        Student student = studentService.enrollStdExam(id,eId);

        return new ResponseEntity<>(student,HttpStatus.OK);

    }
}
