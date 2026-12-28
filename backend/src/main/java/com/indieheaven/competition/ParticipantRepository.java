package com.indieheaven.competition;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    long countByCompetitionId(Long competitionId);
    java.util.List<Participant> findByCompetitionId(Long competitionId);
}