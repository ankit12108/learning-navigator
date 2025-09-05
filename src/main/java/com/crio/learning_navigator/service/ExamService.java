package com.crio.learning_navigator.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import com.crio.learning_navigator.dto.response.ExamResponseDTO;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.repository.ExamRepository;
import com.crio.learning_navigator.repository.StudentRepository;
import com.crio.learning_navigator.repository.SubjectRepository;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private StudentRepository studentRepository;


    public ExamResponseDTO register(Integer subjectId) {

        Optional<Subject> optionalSubject = subjectRepository.findById(subjectId);
    
        if (optionalSubject.isPresent()) {
            Subject subject = optionalSubject.get();
    
            // Build exam with subject, student list, and examName
            Exam exam = Exam.builder()
                    .subject(subject)
                    .examName(subject.getSubjectName() + " EXAM") // save in DB like this
                    .studentList(new ArrayList<>())
                    .build();
    
            // check for duplicate exam
            boolean status = ((Collection<Exam>) examRepository.findAll()).stream()
                    .anyMatch(exm -> exm.getSubject().getId().equals(subject.getId()));
    
            if (status) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Exam already exists for subject id: " + subjectId);
            }
    
            exam = examRepository.save(exam);
    
            return ExamResponseDTO.builder()
                    .id(exam.getExam_id())
                    .examName(exam.getExamName()) 
                    .build();
        } else {
            throw new RuntimeException("Subject not found with id: " + subjectId);
        }
    }
    
    



    public List<Exam> getAllExam() {
        List<Exam> exams = (List<Exam>) examRepository.findAll();
        return exams;
    }


    public Exam findExamById(Integer examId) {
        Optional<Exam> exam = examRepository.findById(examId);
        if (exam.isEmpty()) {
            throw new RuntimeException("this is not valid id");
        }
        return exam.get();
    }
}
