package com.skillexchange.user.repository;

import com.skillexchange.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // Custom queries for skill-based searches
    @Query("SELECT u FROM User u JOIN u.teachSkills s WHERE s = :skill")
    List<User> findByTeachSkillsContaining(@Param("skill") Skill skill);

    @Query("SELECT u FROM User u JOIN u.learnSkills s WHERE s = :skill")
    List<User> findByLearnSkillsContaining(@Param("skill") Skill skill);
}