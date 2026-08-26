package com.skillgapanalyzer;

import com.skillgapanalyzer.model.JobSkill;
import com.skillgapanalyzer.model.Skill;
import com.skillgapanalyzer.util.SkillMatcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SkillMatcherTest {

    private SkillMatcher skillMatcher;

    @BeforeEach
    void setUp() {
        skillMatcher = new SkillMatcher();
    }

    private JobSkill makeJobSkill(String name, String importance) {
        Skill skill = new Skill();
        skill.setName(name);
        JobSkill js = new JobSkill();
        js.setSkill(skill);
        js.setImportance(importance);
        return js;
    }

    @Test
    void testGetMatchedSkills() {
        List<String> userSkills = List.of("Java", "Spring Boot", "Docker");
        List<JobSkill> jobSkills = List.of(
                makeJobSkill("Java", "REQUIRED"),
                makeJobSkill("Spring Boot", "REQUIRED"),
                makeJobSkill("React", "REQUIRED")
        );
        List<String> matched = skillMatcher.getMatchedSkills(userSkills, jobSkills);
        assertThat(matched).containsExactlyInAnyOrder("Java", "Spring Boot");
    }

    @Test
    void testGetMissingSkills() {
        List<String> userSkills = List.of("Java");
        List<JobSkill> jobSkills = List.of(
                makeJobSkill("Java", "REQUIRED"),
                makeJobSkill("Docker", "REQUIRED"),
                makeJobSkill("Kubernetes", "PREFERRED")
        );
        List<String> missing = skillMatcher.getMissingSkills(userSkills, jobSkills);
        assertThat(missing).containsExactly("Docker");
        assertThat(missing).doesNotContain("Kubernetes"); // PREFERRED not included
    }

    @Test
    void testCalculateMatchPercentage_full() {
        List<String> matched = List.of("Java", "Spring Boot", "SQL");
        List<JobSkill> jobSkills = List.of(
                makeJobSkill("Java", "REQUIRED"),
                makeJobSkill("Spring Boot", "REQUIRED"),
                makeJobSkill("SQL", "REQUIRED")
        );
        double pct = skillMatcher.calculateMatchPercentage(matched, jobSkills);
        assertThat(pct).isEqualTo(100.0);
    }

    @Test
    void testCalculateMatchPercentage_partial() {
        List<String> matched = List.of("Java");
        List<JobSkill> jobSkills = List.of(
                makeJobSkill("Java", "REQUIRED"),
                makeJobSkill("Spring Boot", "REQUIRED"),
                makeJobSkill("SQL", "REQUIRED"),
                makeJobSkill("Docker", "REQUIRED")
        );
        double pct = skillMatcher.calculateMatchPercentage(matched, jobSkills);
        assertThat(pct).isEqualTo(25.0);
    }

    @Test
    void testCareerReadinessScore() {
        List<String> userSkills = List.of("Java", "Spring Boot");
        List<JobSkill> jobSkills = List.of(
                makeJobSkill("Java", "REQUIRED"),
                makeJobSkill("Spring Boot", "REQUIRED"),
                makeJobSkill("Docker", "PREFERRED"),
                makeJobSkill("AWS", "PREFERRED")
        );
        int score = skillMatcher.calculateCareerReadinessScore(userSkills, jobSkills);
        assertThat(score).isEqualTo(80); // 100% required (80pts) + 0% preferred (0pts)
    }
}
