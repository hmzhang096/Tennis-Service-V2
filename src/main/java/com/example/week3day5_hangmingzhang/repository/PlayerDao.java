package com.example.week3day5_hangmingzhang.repository;

import com.example.week3day5_hangmingzhang.entity.Player;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlayerDao {

    private final JdbcTemplate jdbcTemplate;
    private final PlayerRowMapper playerRowMapper;

    public PlayerDao(
            JdbcTemplate jdbcTemplate,
            PlayerRowMapper playerRowMapper) {

        this.jdbcTemplate = jdbcTemplate;
        this.playerRowMapper = playerRowMapper;
    }

    public List<Player> getAllPlayers() {
        String sql = "SELECT * FROM players";
        return jdbcTemplate.query(sql, playerRowMapper);
    }

    public List<Player> getPlayersByPage(int page, String fieldName, String direction) {

        int offset = page * 10;

        String order;

        switch (fieldName) {
            case "age":
                order = "birth_date ";
                break;
            case "height":
                order = "height_cm ";
                break;
            case "careerTitle":
                order = "career_titles ";
                break;
            case "careerWins":
                order = "career_wins ";
                break;
            default:
                throw new IllegalArgumentException("Invalid fieldName. Supported inputs are: " +
                                "age, height, careerTitle, careerWins");
        }

        String sortDirection;

        if ("asc".equals(direction)) {
            order = order +  " ASC";
        } else if ("desc".equals(direction)) {
            order = order +  " DESC";
        } else {
            throw new IllegalArgumentException(
                    "Invalid direction. Supported inputs are: asc, desc");
        }

        String sql = "SELECT * FROM players ORDER BY " + order + " LIMIT 10 OFFSET ?";

        return jdbcTemplate.query(
                sql,
                playerRowMapper,
                offset);
    }

    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM players WHERE player_id = ?";
        List<Player> players = jdbcTemplate.query(sql, playerRowMapper, id);
        return players.isEmpty() ? null : players.get(0);
    }

    public int createPlayer(Player player) {
        String sql = "INSERT INTO players " +
                "(first_name, last_name, gender, birth_date, " +
                "height_cm, weight_kg, career_titles, career_wins, " +
                "country, ranking, team_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql, player.getFirstName(), player.getLastName(),
                player.getGender(), player.getBirthDate(), player.getHeightCm(),
                player.getWeightKg(), player.getCareerTitles(), player.getCareerWins(),
                player.getCountry(), player.getRanking(), player.getTeamId());
    }

    public int updatePlayer(int id, Player player) {
        String sql = "UPDATE players SET first_name = ?, last_name = ?, " +
                "gender = ?, birth_date = ?, height_cm = ?, weight_kg = ?, " +
                "career_titles = ?, career_wins = ?, country = ?, " +
                "ranking = ?, team_id = ? WHERE player_id = ?";

        return jdbcTemplate.update(sql, player.getFirstName(), player.getLastName(),
                player.getGender(), player.getBirthDate(), player.getHeightCm(),
                player.getWeightKg(), player.getCareerTitles(), player.getCareerWins(),
                player.getCountry(), player.getRanking(), player.getTeamId(), id);
    }

    public int deletePlayer(int id) {
        String sql = "DELETE FROM players WHERE player_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
