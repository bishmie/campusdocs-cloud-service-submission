package org.example.submissionservice.controller;

import jakarta.validation.Valid;
import org.example.submissionservice.entity.Submission;
import org.example.submissionservice.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public Submission createSubmission(@Valid @RequestBody Submission submission) {
        return submissionService.createSubmission(submission);
    }

    @GetMapping
    public List<Submission> getAllSubmissions() {
        return submissionService.getAllSubmissions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable String id) {
        Submission submission = submissionService.getSubmissionById(id);

        if (submission == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(submission);
    }

    @GetMapping("/student/{studentCode}")
    public List<Submission> getSubmissionsByStudentCode(@PathVariable String studentCode) {
        return submissionService.getSubmissionsByStudentCode(studentCode);
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<Submission> getSubmissionsByAssignmentId(@PathVariable String assignmentId) {
        return submissionService.getSubmissionsByAssignmentId(assignmentId);
    }

    @GetMapping("/assignment/{assignmentId}/student/{studentCode}")
    public ResponseEntity<Submission> getSubmissionByAssignmentAndStudent(
            @PathVariable String assignmentId,
            @PathVariable String studentCode
    ) {
        Submission submission = submissionService.getSubmissionByAssignmentAndStudent(assignmentId, studentCode);

        if (submission == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(submission);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubmission(@PathVariable String id) {
        boolean deleted = submissionService.deleteSubmission(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Submission deleted successfully");
    }
}