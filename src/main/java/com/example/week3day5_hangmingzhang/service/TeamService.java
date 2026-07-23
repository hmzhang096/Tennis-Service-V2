package com.example.week3day5_hangmingzhang.service;

import com.example.week3day5_hangmingzhang.entity.Team;
import com.example.week3day5_hangmingzhang.entity.Player;
import com.example.week3day5_hangmingzhang.dto.PlayerResponse;
import com.example.week3day5_hangmingzhang.dto.PlayerAdminResponse;
import com.example.week3day5_hangmingzhang.repository.TeamDao;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamService {
    private final TeamDao teamDao;

    public TeamService(TeamDao teamDao) {
        this.teamDao = teamDao;
    }

    public List<Team> getAllTeams() {
        return teamDao.getAllTeams();
    }

    public List<PlayerResponse> getRegularPlayersByTeamId(int teamId) {
        return teamDao.getPlayersByTeamId(teamId)
                .stream()
                .map(PlayerResponse::new)
                .collect(Collectors.toList());
    }

    public List<PlayerAdminResponse> getAdminPlayersByTeamId(int teamId) {
        return teamDao.getPlayersByTeamId(teamId)
                .stream()
                .map(PlayerAdminResponse::new)
                .collect(Collectors.toList());
    }
}
