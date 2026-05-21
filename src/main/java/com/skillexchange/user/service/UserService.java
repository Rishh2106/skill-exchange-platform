package com.skillexchange.user.service;

import com.skillexchange.auth.AuthRequest;
import com.skillexchange.auth.AuthResponse;
import com.skillexchange.security.JwtUtil;
import com.skillexchange.skill.Skill;
import com.skillexchange.skill.SkillRepository;
import com.skillexchange.user.User;
import com.skillexchange.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Transactional
    public AuthResponse register(AuthRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName("Temp");
        user.setLastName("User");
        userRepository.save(user);

        String accessToken = jwtUtil.generateToken(user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());

        return new AuthResponse(accessToken, refreshToken, user);
    }

    @Transactional
    public AuthResponse login(AuthRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + request.getEmail()));

        String accessToken = jwtUtil.generateToken(user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());

        return new AuthResponse(accessToken, refreshToken, user);
    }

    @Transactional(readOnly = true)
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }

    @Transactional(readOnly = true)
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    @Transactional
    public User addTeachSkill(Long userId, Long skillId) {
        User user = getUserById(userId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));

        user.getTeachSkills().add(skill);
        return userRepository.save(user);
    }

    @Transactional
    public User removeTeachSkill(Long userId, Long skillId) {
        User user = getUserById(userId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));

        user.getTeachSkills().remove(skill);
        return userRepository.save(user);
    }

    @Transactional
    public User addLearnSkill(Long userId, Long skillId) {
        User user = getUserById(userId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));

        user.getLearnSkills().add(skill);
        return userRepository.save(user);
    }

    @Transactional
    public User removeLearnSkill(Long userId, Long skillId) {
        User user = getUserById(userId);
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));

        user.getLearnSkills().remove(skill);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> findUsersByTeachSkill(Long skillId) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));
        return userRepository.findByTeachSkillsContaining(skill);
    }

    @Transactional(readOnly = true)
    public List<User> findUsersByLearnSkill(Long skillId) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));
        return userRepository.findByLearnSkillsContaining(skill);
    }

    @Transactional(readOnly = true)
    public List<User> findPotentialMatches(Long userId) {
        User user = getUserById(userId);

        // Find users who want to learn what this user teaches
        List<User> potentialTeachers = userRepository.findByLearnSkillsIn(user.getTeachSkills())
                .stream()
                .filter(u -> !u.getId().equals(userId))
                .collect(Collectors.toList());

        // Find users who teach what this user wants to learn
        List<User> potentialLearners = userRepository.findByTeachSkillsIn(user.getLearnSkills())
                .stream()
                .filter(u -> !u.getId().equals(userId))
                .collect(Collectors.toList());

        // Combine and remove duplicates
        potentialTeachers.addAll(potentialLearners);
        return potentialTeachers.stream()
                .distinct()
                .collect(Collectors.toList());
    }
}