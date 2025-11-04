package com.example.goaltracking.controller;

import com.example.goaltracking.model.Goal;
import com.example.goaltracking.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService service;

    public GoalController(GoalService service) {
        this.service = service;
    }

    @PostMapping
    public Goal create(@RequestBody Goal goal) {
        return service.create(goal);
    }

    @GetMapping
    public List<Goal> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goal> getById(@PathVariable Long id) {
        Goal goal = service.getById(id);
        return (goal != null) ? ResponseEntity.ok(goal) : ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{category}")
    public List<Goal> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/status/{completed}")
    public List<Goal> getByStatus(@PathVariable boolean completed) {
        return service.getByStatus(completed);
    }

    @PutMapping("/{id}")
    public Goal update(@PathVariable Long id, @RequestBody Goal goal) {
        return service.update(id, goal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
