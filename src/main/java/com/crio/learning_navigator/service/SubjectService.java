package com.crio.learning_navigator.service;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.repository.SubjectRepository;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public Subject register(String subjectName) {

        return subjectRepository.save(Subject.builder()
                .subjectName(subjectName)
                        .students(new ArrayList<>())
                .build());
    }

    public Subject findSubById(Integer subjectId) {
            Optional<Subject> subject = subjectRepository.findById(subjectId);
            if(subject.isEmpty()){
                throw new RuntimeException("ID not found for the given student");
            }
            return subject.get();
    }

    public List<Subject> findSubject() {
        return (List<Subject>) subjectRepository.findAll();
    }
}
