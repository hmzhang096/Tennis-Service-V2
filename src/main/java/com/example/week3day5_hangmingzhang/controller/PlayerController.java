package com.example.week3day5_hangmingzhang.controller;

import com.example.week3day5_hangmingzhang.entity.Player;
import com.example.week3day5_hangmingzhang.service.PlayerService;
import com.example.week3day5_hangmingzhang.dto.PlayerCreationRequest;
import com.example.week3day5_hangmingzhang.dto.PlayerUpdateRequest;
import com.example.week3day5_hangmingzhang.dto.PlayerResponse;
import com.example.week3day5_hangmingzhang.dto.PlayerAdminResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/v1/players")
public class PlayerController {
    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public ResponseEntity<?> getAllPlayers(
            @RequestParam(defaultValue = "false") boolean isAdmin) {

        if (isAdmin) {
            return ResponseEntity.ok(playerService.getAdminPlayers());
        }

        return ResponseEntity.ok(playerService.getPlayers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPlayerById(
            @PathVariable int id, @RequestParam(defaultValue = "false") boolean isAdmin) {

        if (isAdmin) {
            PlayerAdminResponse player = playerService.getAdminPlayerById(id);

            if (player == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(player);
        }

        PlayerResponse player = playerService.getPlayerById(id);

        if (player == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(player);
    }

    @PostMapping
    public ResponseEntity<String> createPlayer(@RequestBody PlayerCreationRequest request) {
        boolean created = playerService.createPlayer(request);

        if (!created) {
            return ResponseEntity.status(500).build();
        }

        return ResponseEntity.ok("Player created.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePlayer(@PathVariable int id,
                                               @RequestBody PlayerUpdateRequest request) {
        boolean updated = playerService.updatePlayer(id, request);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Player updated.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlayer(@PathVariable int id) {
        boolean deleted = playerService.deletePlayer(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Player deleted.");
    }
}
