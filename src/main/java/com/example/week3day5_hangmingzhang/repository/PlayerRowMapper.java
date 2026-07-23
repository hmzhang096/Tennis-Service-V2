package com.example.week3day5_hangmingzhang.repository;

import com.example.week3day5_hangmingzhang.entity.Player;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class PlayerRowMapper implements RowMapper<Player> {

    @Override
    public Player mapRow(ResultSet rs, int rowNum) throws SQLException {
        Player player = new Player();

        player.setPlayerId(rs.getInt("player_id"));
        player.setFirstName(rs.getString("first_name"));
        player.setLastName(rs.getString("last_name"));
        player.setGender(rs.getString("gender"));

        if (rs.getDate("birth_date") != null) {
            player.setBirthDate(rs.getDate("birth_date").toLocalDate());
        }

        player.setHeightCm(rs.getDouble("height_cm"));
        player.setWeightKg(rs.getDouble("weight_kg"));
        player.setCareerTitles(rs.getInt("career_titles"));
        player.setCareerWins(rs.getInt("career_wins"));
        player.setCountry(rs.getString("country"));
        player.setRanking(rs.getInt("ranking"));

        int teamId = rs.getInt("team_id");

        if (rs.wasNull()) {
            player.setTeamId(null);
        } else {
            player.setTeamId(teamId);
        }

        return player;
    }
}
