package com.skillexchange.user;

import com.skillexchange.auth.AuthRequest;
import com.skillexchange.auth.AuthResponse;
import com.skillexchange.user.service.UserService;
import com.skillexchange.skill.Skill;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/{id}/skills")
    public ResponseEntity<List<Skill>> getAllSkills(@PathVariable Long id) {
        // We don't actually need the user id for this, but we keep it in the path for consistency
        return ResponseEntity.ok(userService.getAllSkills());
    }

    @PostMapping("/{userId}/teach-skills/{skillId}")
    public ResponseEntity<User> addTeachSkill(@PathVariable Long userId, @PathVariable Long skillId) {
        User updatedUser = userService.addTeachSkill(userId, skillId);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}/teach-skills/{skillId}")
    public ResponseEntity<User> removeTeachSkill(@PathVariable Long userId, @PathVariable Long skillId) {
        User updatedUser = userService.removeTeachSkill(userId, skillId);
        return ResponseEntity.ok(updatedUser);
    }

    @PostMapping("/{userId}/learn-skills/{skillId}")
    public ResponseEntity<User> addLearnSkill(@PathVariable Long userId, @PathVariable Long skillId) {
        User updatedUser = userService.addLearnSkill(userId, skillId);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}/learn-skills/{skillId}")
    public ResponseEntity<User> removeLearnSkill(@PathVariable Long userId, @PathVariable Long skillId) {
        User updatedUser = userService.removeLearnSkill(userId, skillId);
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/{id}/matches")
    public ResponseEntity<List<User>> getPotentialMatches(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findPotentialMatches(id));
    }

    // We can also add endpoints for registration and login if we want to keep them in UserController,
    // but they are currently in AuthController. We'll leave them there for now.
}