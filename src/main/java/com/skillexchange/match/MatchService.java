package com.skillexchange.match;

import com.skillexchange.skill.Skill;
import com.skillexchange.user.User;
import com.skillexchange.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final UserService userService;

    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Match> getMatchById(Long id) {
        return matchRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByRequester(Long userId) {
        return matchRepository.findByRequesterId(userId);
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByProvider(Long userId) {
        return matchRepository.findByProviderId(userId);
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByStatus(Match.MatchStatus status) {
        return matchRepository.findByStatus(status);
    }

    @Transactional
    public Match createMatch(Long requesterId, Long providerId, Long skillId) {
        User requester = userService.getUserById(requesterId);
        User provider = userService.getUserById(providerId);
        // In a real app, we'd fetch the skill from skill repository
        // For now, we'll just set it to null and assume it's validated elsewhere
        Skill skill = null; // Would normally fetch from skill service

        Match match = Match.builder()
                .requester(requester)
                .provider(provider)
                .skill(skill)
                .status(Match.MatchStatus.PENDING)
                .build();

        return matchRepository.save(match);
    }

    @Transactional
    public Match updateMatchStatus(Long id, Match.MatchStatus status) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found with id: " + id));

        match.setStatus(status);
        return matchRepository.save(match);
    }

    @Transactional
    public void deleteMatch(Long id) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found with id: " + id));
        matchRepository.delete(match);
    }

    @Transactional(readOnly = true)
    public List<Match> getPendingMatchesForUser(Long userId) {
        // Find matches where user is either requester or provider and status is PENDING
        return matchRepository.findByRequesterIdOrProviderIdAndStatus(userId, userId, Match.MatchStatus.PENDING);
    }
}