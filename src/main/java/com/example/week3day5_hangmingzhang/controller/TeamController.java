package com.example.week3day5_hangmingzhang.controller;

import com.example.week3day5_hangmingzhang.entity.Player;
import com.example.week3day5_hangmingzhang.entity.Team;
import com.example.week3day5_hangmingzhang.service.TeamService;
import com.example.week3day5_hangmingzhang.dto.PlayerResponse;
import com.example.week3day5_hangmingzhang.dto.PlayerAdminResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/teams")
public class TeamController {
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public List<Team> getAllTeams() {
        return teamService.getAllTeams();
    }

    @GetMapping("/{id}/players")
    public ResponseEntity<?> getPlayersByTeamId(
            @PathVariable int id,
            @RequestParam(defaultValue = "false") boolean isAdmin) {

        if (isAdmin) {
            List<PlayerAdminResponse> players = teamService.getAdminPlayersByTeamId(id);

            return ResponseEntity.ok(players);
        }

        List<PlayerResponse> players =
                teamService.getRegularPlayersByTeamId(id);

        return ResponseEntity.ok(players);
    }
}
