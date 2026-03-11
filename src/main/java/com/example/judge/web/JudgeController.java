// src/main/java/com/example/judge/web/JudgeController.java
package com.example.judge.web;

import com.example.judge.model.*;
import com.example.judge.repo.LeaderboardRepository;
import com.example.judge.repo.ProblemRepository;
import com.example.judge.service.CodeEvaluator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Controller
public class JudgeController {

    private final ProblemRepository problemRepo;
    private final LeaderboardRepository leaderboardRepo;
    private final CodeEvaluator evaluator;

    public JudgeController(ProblemRepository problemRepo,
                           LeaderboardRepository leaderboardRepo,
                           CodeEvaluator evaluator) {
        this.problemRepo = problemRepo;
        this.leaderboardRepo = leaderboardRepo;
        this.evaluator = evaluator;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("problems", problemRepo.findAll());
        return "index";
    }

    @GetMapping("/problems/{id}")
    public String problemView(@PathVariable int id,
                              @RequestParam(value = "username", required = false) String username,
                              Model model) {
        Problem problem = problemRepo.findById(id);
        if (problem == null) {
            return "redirect:/";
        }
        model.addAttribute("problem", problem);
        model.addAttribute("username", username == null ? "" : username);
        model.addAttribute("code", problem.getStarterCode());
        model.addAttribute("result", null);
        return "problem";
    }

    @PostMapping("/problems/{id}")
    public String submit(@PathVariable int id,
                         @RequestParam String username,
                         @RequestParam String code,
                         Model model) {
        Problem problem = problemRepo.findById(id);
        if (problem == null) return "redirect:/";

        EvaluationResult result = evaluator.evaluate(code, problem);

        if (result.isPassed()) {
            LeaderboardEntry entry = new LeaderboardEntry();
            entry.setUsername(username.isBlank() ? "Anonymous" : username.trim());
            entry.setProblemId(problem.getId());
            entry.setProblemTitle(problem.getTitle());
            entry.setTimestamp(Instant.now().toString());
            leaderboardRepo.add(entry);
        }

        model.addAttribute("problem", problem);
        model.addAttribute("username", username);
        model.addAttribute("code", code);
        model.addAttribute("result", result);
        return "problem";
    }

    @GetMapping("/leaderboard")
    public String leaderboard(Model model) {
        List<LeaderboardEntry> entries = leaderboardRepo.findAll();
        entries.sort(Comparator.comparing(LeaderboardEntry::getTimestamp).reversed());
        model.addAttribute("leaderboard", entries);
        return "leaderboard";
    }
}