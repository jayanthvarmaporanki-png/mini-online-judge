// src/main/java/com/example/judge/repo/LeaderboardRepository.java
package com.example.judge.repo;

import com.example.judge.model.LeaderboardEntry;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class LeaderboardRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("leaderboard.json");

    public synchronized List<LeaderboardEntry> findAll() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<LeaderboardEntry>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public synchronized void add(LeaderboardEntry entry) {
        List<LeaderboardEntry> entries = findAll();
        entries.add(entry);
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, entries);
        } catch (Exception ignored) {
        }
    }
}