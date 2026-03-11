// src/main/java/com/example/judge/model/LeaderboardEntry.java
package com.example.judge.model;

public class LeaderboardEntry {
    private String username;
    private int problemId;
    private String problemTitle;
    private String timestamp;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public int getProblemId() { return problemId; }
    public void setProblemId(int problemId) { this.problemId = problemId; }
    public String getProblemTitle() { return problemTitle; }
    public void setProblemTitle(String problemTitle) { this.problemTitle = problemTitle; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}