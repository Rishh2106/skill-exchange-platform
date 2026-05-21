package com.skillexchange.skill;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    @Transactional(readOnly = true)
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Skill> getSkillByName(String name) {
        return Optional.ofNullable(skillRepository.findByName(name));
    }

    @Transactional
    public Skill createSkill(Skill skill) {
        // Check if skill with this name already exists
        if (skillRepository.findByName(skill.getName()) != null) {
            throw new IllegalArgumentException("Skill with name '" + skill.getName() + "' already exists");
        }
        return skillRepository.save(skill);
    }

    @Transactional
    public Skill updateSkill(Long id, Skill skillDetails) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + id));

        // Check if another skill with this name already exists (excluding current)
        Skill existingSkill = skillRepository.findByName(skillDetails.getName());
        if (existingSkill != null && !existingSkill.getId().equals(id)) {
            throw new IllegalArgumentException("Skill with name '" + skillDetails.getName() + "' already exists");
        }

        skill.setName(skillDetails.getName());
        skill.setCategory(skillDetails.getCategory());
        skill.setDescription(skillDetails.getDescription());

        return skillRepository.save(skill);
    }

    @Transactional
    public void deleteSkill(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + id));
        skillRepository.delete(skill);
    }
}