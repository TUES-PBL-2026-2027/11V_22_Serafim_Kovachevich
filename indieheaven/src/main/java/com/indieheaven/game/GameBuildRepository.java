package com.indieheaven.game;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GameBuildRepository extends JpaRepository<GameBuild, Long> {
    List<GameBuild> findByGameIdOrderByUploadedAtDesc(Long gameId);
    boolean existsByGameIdAndVersion(Long gameId, String version);
}