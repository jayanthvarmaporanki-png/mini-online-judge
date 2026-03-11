// src/main/java/com/example/judge/model/TestResult.java
package com.example.judge.model;

import java.util.Map;

public class TestResult {
    private int id;
    private Map<String, Object> input;
    private Object expected;
    private Object got;
    private boolean passed;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Map<String, Object> getInput() { return input; }
    public void setInput(Map<String, Object> input) { this.input = input; }
    public Object getExpected() { return expected; }
    public void setExpected(Object expected) { this.expected = expected; }
    public Object getGot() { return got; }
    public void setGot(Object got) { this.got = got; }
    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }
}