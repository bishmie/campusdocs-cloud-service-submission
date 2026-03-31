package org.example.submissionservice.service;

import org.example.submissionservice.entity.Submission;
import org.example.submissionservice.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionService(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    public Submission createSubmission(Submission submission) {
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setStatus("SUBMITTED");
        return submissionRepository.save(submission);
    }

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    public Submission getSubmissionById(String id) {
        return submissionRepository.findById(id).orElse(null);
    }

    public List<Submission> getSubmissionsByStudentCode(String studentCode) {
        return submissionRepository.findByStudentCode(studentCode);
    }

    public List<Submission> getSubmissionsByAssignmentId(String assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    public Submission getSubmissionByAssignmentAndStudent(String assignmentId, String studentCode) {
        return submissionRepository.findByAssignmentIdAndStudentCode(assignmentId, studentCode).orElse(null);
    }

    public boolean deleteSubmission(String id) {
        Submission existingSubmission = submissionRepository.findById(id).orElse(null);

        if (existingSubmission == null) {
            return false;
        }

        submissionRepository.deleteById(id);
        return true;
    }
}