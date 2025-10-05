package com.back.workback.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.back.workback.model.Favorites;
import com.back.workback.model.Work;
import com.back.workback.repository.FavoriteRepository;
import com.back.workback.repository.AuthRepository;
import com.back.workback.repository.WorkRepository;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private WorkRepository workRepository;

    public Favorites toggleFavorite(Long userId, Long workId) {
        Optional<Favorites> existing = favoriteRepository.findByUserIdAndWorkId(userId, workId);

        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return null; // удалили из избранного
        } else {
            Favorites favorite = new Favorites();
            favorite.setUser(authRepository.findById(userId).orElseThrow());
            favorite.setWork(workRepository.findById(workId).orElseThrow());
            return favoriteRepository.save(favorite);
        }
    }

    public List<Work> getUserFavorites(Long userId) {
        List<Favorites> favorites = favoriteRepository.findByUserId(userId);
        return favorites.stream().map(Favorites::getWork).toList();
    }
}