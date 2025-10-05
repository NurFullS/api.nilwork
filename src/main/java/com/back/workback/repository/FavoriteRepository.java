package com.back.workback.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.back.workback.model.Favorites;

public interface FavoriteRepository extends JpaRepository<Favorites, Long> {
    Optional<Favorites> findByUserIdAndWorkId(Long userId, Long workId);

    List<Favorites> findByUserId(Long userId);
}