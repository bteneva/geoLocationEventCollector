package com.example.demo.controller;

import com.example.demo.model.Report;
import com.example.demo.repository.ReportRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportRepository repo;

    public ReportController(ReportRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Report> getAllReports() {
        return repo.findAll();
    }

    @PostMapping
    public Report createReport(@RequestBody Report report) {
        return repo.save(report);
    }
}
