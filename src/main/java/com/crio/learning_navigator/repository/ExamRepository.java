package com.crio.learning_navigator.repository;


import com.crio.learning_navigator.entity.Exam;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamRepository extends CrudRepository<Exam,Integer> {
}
