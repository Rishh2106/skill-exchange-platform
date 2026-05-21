package com.skillexchange.match;

import com.skillexchange.match.Match.MatchStatus;
import com.skillexchange.skill.Skill;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {
        return ResponseEntity.ok(matchService.getAllMatches());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Match> getMatchById(@PathVariable Long id) {
        return matchService.getMatchById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/requester/{userId}")
    public ResponseEntity<List<Match>> getMatchesByRequester(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService.getMatchesByRequester(userId));
    }

    @GetMapping("/provider/{userId}")
    public ResponseEntity<List<Match>> getMatchesByProvider(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService.getMatchesByProvider(userId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Match>> getMatchesByStatus(@PathVariable MatchStatus status) {
        return ResponseEntity.ok(matchService.getMatchesByStatus(status));
    }

    @PostMapping
    public ResponseEntity<Match> createMatch(@RequestParam Long requesterId,
                                             @RequestParam Long providerId,
                                             @RequestParam Long skillId) {
        Match match = matchService.createMatch(requesterId, providerId, skillId);
        return ResponseEntity.ok(match);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Match> updateMatchStatus(@PathVariable Long id,
                                                   @RequestParam Match.MatchStatus status) {
        Match updatedMatch = matchService.updateMatchStatus(id, status);
        return ResponseEntity.ok(updatedMatch);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        matchService.deleteMatch(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}/pending")
    public ResponseEntity<List<Match>> getPendingMatchesForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService.getPendingMatchesForUser(userId));
    }
}