package com.example.week3day5_hangmingzhang.repository;

import com.example.week3day5_hangmingzhang.entity.Team;
import com.example.week3day5_hangmingzhang.entity.Player;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TeamDao {

    private final JdbcTemplate jdbcTemplate;
    private final TeamRowMapper teamRowMapper;
    private final PlayerRowMapper playerRowMapper;

    public TeamDao(JdbcTemplate jdbcTemplate, TeamRowMapper teamRowMapper,
                   PlayerRowMapper playerRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.teamRowMapper = teamRowMapper;
        this.playerRowMapper = playerRowMapper;
    }

    public List<Team> getAllTeams() {
        String sql = "SELECT * FROM teams";

        return jdbcTemplate.query(sql, teamRowMapper);
    }

    public List<Player> getPlayersByTeamId(int teamId) {
        String sql = "SELECT * FROM players WHERE team_id = ?";

        return jdbcTemplate.query(sql, playerRowMapper, teamId);
    }
}
