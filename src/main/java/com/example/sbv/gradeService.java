package com.example.sbv;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class gradeService {

    // Must be 'final' for constructor injection to work safely
    private final gradeRepo gradeRepo; 

    // Constructor added back so Spring can inject the repository
    public gradeService(gradeRepo gradeRepo) {
        this.gradeRepo = gradeRepo;
    }

    public grade savegrade(grade grade) {
        return gradeRepo.save(grade);
    }

    public List<grade> getAllgrades() {
        return gradeRepo.findAll();
    }

    public grade getgradeByIndexno(String indexno) {
        return gradeRepo.findById(indexno).orElse(null);
    }

    public grade updategrade(String indexno, grade gradeData) {
        grade existing = gradeRepo.findById(indexno).orElse(null);
        
        if (existing != null) {
            existing.setName(gradeData.getName());
            existing.setDob(gradeData.getDob());
            existing.setGpa(gradeData.getGpa());
            
            return gradeRepo.save(existing);
        }
        
        return null;
    }

    public void deletegrade(String indexno) {
        gradeRepo.deleteById(indexno);
    }
}