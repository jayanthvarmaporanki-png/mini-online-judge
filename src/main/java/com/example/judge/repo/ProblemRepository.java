// src/main/java/com/example/judge/repo/ProblemRepository.java
package com.example.judge.repo;

import com.example.judge.model.Problem;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.List;

@Repository
public class ProblemRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private List<Problem> problems;

    @PostConstruct
    public void init() throws Exception {
        try (InputStream is = getClass().getResourceAsStream("/problems.json")) {
            problems = mapper.readValue(is, new TypeReference<List<Problem>>() {});
        }
    }

    public List<Problem> findAll() {
        return problems;
    }

    public Problem findById(int id) {
        return problems.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}