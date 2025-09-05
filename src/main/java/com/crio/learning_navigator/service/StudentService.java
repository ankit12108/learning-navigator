package com.crio.learning_navigator.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.security.auth.Subject;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Student;
import com.crio.learning_navigator.exception.AlreadyEnrolledException;
import com.crio.learning_navigator.repository.ExamRepository;
import com.crio.learning_navigator.repository.StudentRepository;
import com.crio.learning_navigator.repository.SubjectRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Student> getAllStudents() {
        return (List<Student>) studentRepository.findAll();
    }


    public Student register(String studentName) {

        return studentRepository.save(Student.builder().name(studentName).exams(new ArrayList<>())
                .subjects(new ArrayList<>()).build());
    }

    public Student enrollStudentStd(Integer studentId, Integer subjectId) {
        // First validate the student
        Optional<Student> std = studentRepository.findById(studentId);
        Optional<com.crio.learning_navigator.entity.Subject> sub =
                subjectRepository.findById(subjectId);

        Student student = std.orElseThrow(
                () -> new RuntimeException("Student with id " + studentId + " not found"));

        com.crio.learning_navigator.entity.Subject subject = sub.orElseThrow(
                () -> new RuntimeException("Subject with id " + subjectId + " not found"));

        // Check if student already enrolled
       boolean alreadyEnrolled = student.getSubjects().stream().anyMatch(s-> s.getId().equals(subjectId));

        if (alreadyEnrolled) {
            throw new AlreadyEnrolledException(
                "Student with id: " + studentId + " has already enrolled in subject"
            );
        }
            
        // Add student to subject
        subject.getStudents().add(student);
        student.getSubjects().add(subject); // keep both sides consistent

        return studentRepository.save(student);
    }

    public Student enrollStdExam(Integer studentId, Integer examId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student with id " + studentId + " not found"));
    
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Exam with id " + examId + " not found"));
    
        // First we will check whether student is enrolled in the subject of this exam
        List<com.crio.learning_navigator.entity.Subject> stdSubjectList = student.getSubjects();
        String examName = exam.getSubject().getSubjectName(); // e.g., "DSA EXAM"
    
        boolean enrolledInSubject = stdSubjectList.stream()
                .anyMatch(sub -> sub.getSubjectName().equals(exam.getSubject().getSubjectName()));
    
        if (!enrolledInSubject) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Student with id: " + studentId + " is not enrolled in subject "
                            + exam.getSubject().getSubjectName());
        }
    
        // Prevent duplicate exam enrollment
        List<Exam> stdExamList = student.getExams();
        if (stdExamList.stream().anyMatch(e -> e.getExam_id().equals(examId))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
            "Student with id: " + studentId + " has already enrolled for this particular exam with id: " + examId);
        }
    
        // Enroll student in exam
        stdExamList.add(exam);
        student.setExams(stdExamList);
    
        return studentRepository.save(student);
    }
    

    public Student findStdById(Integer studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            throw new RuntimeException("UserId Not found exception");
        }


        return student.get();
    }
}

