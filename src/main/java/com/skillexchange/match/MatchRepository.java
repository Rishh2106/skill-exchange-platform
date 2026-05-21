package com.skillexchange.match;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    // Find matches where the given user is the requester
    List<Match> findByRequesterId(Long userId);

    // Find matches where the given user is the provider
    List<Match> findByProviderId(Long userId);

    // Find matches by status
    List<Match> findByStatus(Match.MatchStatus status);

    // Find pending matches for a user (either as requester or provider)
    List<Match> findByRequesterIdOrProviderIdAndStatus(Long requesterId, Long providerId, Match.MatchStatus status);
}