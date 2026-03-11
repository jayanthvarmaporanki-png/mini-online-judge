// src/main/java/com/example/judge/model/TestCase.java
package com.example.judge.model;

import java.util.Map;

public class TestCase {
    private Map<String, Object> input;
    private Object output;

    public Map<String, Object> getInput() {
        return input;
    }
    public void setInput(Map<String, Object> input) {
        this.input = input;
    }
    public Object getOutput() {
        return output;
    }
    public void setOutput(Object output) {
        this.output = output;
    }
}