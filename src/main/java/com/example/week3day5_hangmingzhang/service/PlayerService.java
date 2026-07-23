package com.example.week3day5_hangmingzhang.service;

import com.example.week3day5_hangmingzhang.entity.Player;
import com.example.week3day5_hangmingzhang.repository.PlayerDao;
import com.example.week3day5_hangmingzhang.dto.PlayerCreationRequest;
import com.example.week3day5_hangmingzhang.dto.PlayerUpdateRequest;
import com.example.week3day5_hangmingzhang.dto.PlayerResponse;
import com.example.week3day5_hangmingzhang.dto.PlayerAdminResponse;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlayerService {
    private final PlayerDao playerDao;

    public PlayerService(PlayerDao playerDao) {
        this.playerDao = playerDao;
    }

    public List<PlayerResponse> getPlayers() {
        return playerDao.getAllPlayers()
                .stream()
                .map(PlayerResponse::new)
                .collect(Collectors.toList());
    }

    public List<PlayerAdminResponse> getAdminPlayers() {
        return playerDao.getAllPlayers()
                .stream()
                .map(PlayerAdminResponse::new)
                .collect(Collectors.toList());
    }

    public List<PlayerResponse> getPlayersByPage(int page, String fieldName, String direction) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        return playerDao.getPlayersByPage(page, fieldName, direction)
                .stream()
                .map(PlayerResponse::new)
                .collect(Collectors.toList());
    }

    public PlayerResponse getPlayerById(int id) {
        Player player = playerDao.getPlayerById(id);

        return player == null ? null : new PlayerResponse(player);
    }

    public PlayerAdminResponse getAdminPlayerById(int id) {
        Player player = playerDao.getPlayerById(id);

        return player == null ? null : new PlayerAdminResponse(player);
    }

    public boolean createPlayer(PlayerCreationRequest request) {
        Player player = new Player();

        player.setFirstName(request.getFirstName());
        player.setLastName(request.getLastName());
        player.setGender(request.getGender());
        player.setBirthDate(request.getBirthDate());
        player.setHeightCm(request.getHeightCm());
        player.setWeightKg(request.getWeightKg());
        player.setCareerTitles(request.getCareerTitles());
        player.setCareerWins(request.getCareerWins());
        player.setCountry(request.getCountry());
        player.setRanking(request.getRanking());
        player.setTeamId(request.getTeamId());

        return playerDao.createPlayer(player) > 0;
    }

    public boolean updatePlayer(int id, PlayerUpdateRequest request) {
        Player existingPlayer = playerDao.getPlayerById(id);

        if (existingPlayer == null) {
            return false;
        }

        existingPlayer.setFirstName(request.getFirstName());
        existingPlayer.setLastName(request.getLastName());
        existingPlayer.setGender(request.getGender());
        existingPlayer.setBirthDate(request.getBirthDate());
        existingPlayer.setHeightCm(request.getHeightCm());
        existingPlayer.setWeightKg(request.getWeightKg());
        existingPlayer.setCareerTitles(request.getCareerTitles());
        existingPlayer.setCareerWins(request.getCareerWins());
        existingPlayer.setCountry(request.getCountry());
        existingPlayer.setRanking(request.getRanking());
        existingPlayer.setTeamId(request.getTeamId());

        return playerDao.updatePlayer(id, existingPlayer) > 0;
    }

    public boolean deletePlayer(int id){
        return playerDao.deletePlayer(id) > 0;
    }
}