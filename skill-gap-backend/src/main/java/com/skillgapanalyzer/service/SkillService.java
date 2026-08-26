package com.skillgapanalyzer.service;

import com.skillgapanalyzer.model.Skill;
import com.skillgapanalyzer.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public List<Skill> searchSkills(String query) {
        return skillRepository.searchByName(query);
    }

    public List<String> getAllCategories() {
        return skillRepository.findAllCategories();
    }

    public List<Skill> getSkillsByCategory(String category) {
        return skillRepository.findByCategory(category);
    }
}
