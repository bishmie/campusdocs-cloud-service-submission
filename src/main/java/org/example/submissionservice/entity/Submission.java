package org.example.submissionservice.entity;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "submissions")
public class Submission {

    @Id
    private String id;

    @NotBlank
    private String assignmentId;

    @NotBlank
    private String studentCode;

    @NotBlank
    private String answerFileName;

    private LocalDateTime submittedAt;

    @NotBlank
    private String status;

    public Submission() {
    }

    public Submission(String id, String assignmentId, String studentCode, String answerFileName, LocalDateTime submittedAt, String status) {
        this.id = id;
        this.assignmentId = assignmentId;
        this.studentCode = studentCode;
        this.answerFileName = answerFileName;
        this.submittedAt = submittedAt;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getAnswerFileName() {
        return answerFileName;
    }

    public void setAnswerFileName(String answerFileName) {
        this.answerFileName = answerFileName;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}