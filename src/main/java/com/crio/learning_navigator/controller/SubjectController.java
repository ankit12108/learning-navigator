package com.crio.learning_navigator.controller;


import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import com.crio.learning_navigator.dto.request.SubjectRequestDTO;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.repository.SubjectRepository;
import com.crio.learning_navigator.service.SubjectService;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;
    @Autowired
    private SubjectRepository subjectRepository;

    @GetMapping
    public ResponseEntity<List<Subject>> getALllStudent(){
        try{
            List<Subject> subjects = subjectService.findSubject();
            return new ResponseEntity<>(subjects,HttpStatus.OK);
        }catch (Exception e) {
            throw new RuntimeException("this is not valid path");
        }
    }

    @GetMapping("/{subject_id}")
    public ResponseEntity<Subject> studentById(@PathVariable("subject_id") Integer id){
        try{
            Subject subject = subjectService.findSubById(id);
           return new ResponseEntity<>(subject,HttpStatus.OK);
        }catch(Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SubjectRequestDTO requestDTO)
    {
        try
        {
            Subject subject = subjectService.register(requestDTO.getSubjectName());
            if(subject != null)
            {
                return new ResponseEntity<>(subject, HttpStatus.CREATED);
            }
            else
            {
                return new ResponseEntity<>("Error while register subject", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        catch (Exception exception)
        {
            return new ResponseEntity<>("Error while register subject", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
