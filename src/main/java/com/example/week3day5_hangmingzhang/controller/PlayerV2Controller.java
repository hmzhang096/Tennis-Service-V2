package com.example.week3day5_hangmingzhang.controller;

import com.example.week3day5_hangmingzhang.dto.PlayerResponse;
import com.example.week3day5_hangmingzhang.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v2/players")
public class PlayerV2Controller {
    private final PlayerService playerService;

    public PlayerV2Controller(PlayerService playerService) {this.playerService = playerService;}

    @GetMapping
    public ResponseEntity<List<PlayerResponse>> getPlayers(
            @RequestParam int page, @RequestParam String fieldName, @RequestParam String direction) {

        List<PlayerResponse> players =
                playerService.getPlayersByPage(page, fieldName, direction);

        return ResponseEntity.ok(players);
    }
}
