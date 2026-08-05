package com.example.sbv;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades") // Standard convention is lowercase for URLs
public class gradeController {

    private final gradeService gradeService;

    // Constructor Injection
    public gradeController(gradeService gradeService) {
        this.gradeService = gradeService;
    }

    // CREATE 
    @PostMapping
    public ResponseEntity<grade> creategrade(@RequestBody grade grade) {
        grade savedgrade = gradeService.savegrade(grade);
        return new ResponseEntity<>(savedgrade, HttpStatus.CREATED);
    }

    // READ all grades
    @GetMapping
    public ResponseEntity<List<grade>> getAllgrades() {
        List<grade> grades = gradeService.getAllgrades();
        return ResponseEntity.ok(grades);
    }

    // READ a single grade by indexno
    @GetMapping("/{indexno}")
    public ResponseEntity<grade> getgradeByIndexno(@PathVariable String indexno) {
        grade grade = gradeService.getgradeByIndexno(indexno);
        return ResponseEntity.ok(grade);
    }

    // UPDATE a grade
    @PutMapping("/{indexno}")
    public ResponseEntity<grade> updategrade(@PathVariable String indexno, @RequestBody grade gradeData) {
        grade updatedgrade = gradeService.updategrade(indexno, gradeData);
        return ResponseEntity.ok(updatedgrade);
    }

    // DELETE a grade
    @DeleteMapping("/{indexno}")
    public ResponseEntity<Void> deletegrade(@PathVariable String indexno) {
        gradeService.deletegrade(indexno);
        return ResponseEntity.noContent().build();
    }
}