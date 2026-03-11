// src/main/java/com/example/judge/model/EvaluationResult.java
package com.example.judge.model;

import java.util.List;

public class EvaluationResult {
    private boolean passed;
    private String error;
    private List<TestResult> details;

    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public List<TestResult> getDetails() { return details; }
    public void setDetails(List<TestResult> details) { this.details = details; }
}