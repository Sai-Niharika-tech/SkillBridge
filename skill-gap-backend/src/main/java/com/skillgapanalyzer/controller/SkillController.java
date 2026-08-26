package com.skillgapanalyzer.controller;

import com.skillgapanalyzer.model.Skill;
import com.skillgapanalyzer.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;

    /**
     * Returns all skills in the database.
     */
    @GetMapping
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    /**
     * Search skills by name (for autocomplete).
     */
    @GetMapping("/search")
    public ResponseEntity<List<Skill>> searchSkills(@RequestParam String query) {
        return ResponseEntity.ok(skillService.searchSkills(query));
    }

    /**
     * Returns all distinct skill categories.
     * Public endpoint - no auth required.
     */
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(skillService.getAllCategories());
    }

    /**
     * Returns all skills in a specific category.
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Skill>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(skillService.getSkillsByCategory(category));
    }

    /**
     * Returns a grouped map: category -> [skills].
     */
    @GetMapping("/grouped")
    public ResponseEntity<Map<String, List<String>>> getGroupedSkills() {
        List<String> categories = skillService.getAllCategories();
        Map<String, List<String>> grouped = new java.util.LinkedHashMap<>();
        for (String cat : categories) {
            List<String> names = skillService.getSkillsByCategory(cat)
                    .stream()
                    .map(Skill::getName)
                    .toList();
            grouped.put(cat, names);
        }
        return ResponseEntity.ok(grouped);
    }
}
