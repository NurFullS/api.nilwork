package com.back.workback.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.back.workback.model.Auth;
import com.back.workback.model.Favorites;
import com.back.workback.model.Work;
import com.back.workback.service.FavoriteService;

@RestController
@RequestMapping("/favorites")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @GetMapping
    public List<Work> getUserFavorites(@AuthenticationPrincipal Auth authUser) {
        return favoriteService.getUserFavorites(authUser.getId());
    }

    @PostMapping("/toggle/{workId}")
    public Work toggleFavorite(@AuthenticationPrincipal Auth authUser, @PathVariable Long workId) {
        Favorites fav = favoriteService.toggleFavorite(authUser.getId(), workId);
        return fav != null ? fav.getWork() : null;
    }
}