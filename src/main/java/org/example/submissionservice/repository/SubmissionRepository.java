package org.example.submissionservice.repository;

import org.example.submissionservice.entity.Submission;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends MongoRepository<Submission, String> {
    List<Submission> findByStudentCode(String studentCode);
    List<Submission> findByAssignmentId(String assignmentId);
    Optional<Submission> findByAssignmentIdAndStudentCode(String assignmentId, String studentCode);
}