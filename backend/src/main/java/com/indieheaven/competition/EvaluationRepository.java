package com.indieheaven.competition;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByCompetitionId(Long competitionId);
    Optional<Evaluation> findBySubmissionIdAndCriterionIdAndEvaluatorId(
            Long submissionId, Long criterionId, Long evaluatorId);
}