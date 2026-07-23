package com.example.week3day5_hangmingzhang.dto;

import com.example.week3day5_hangmingzhang.entity.Player;

import java.time.LocalDate;
import java.time.Period;

public class PlayerAdminResponse {

    private int playerId;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate birthDate;
    private int age;
    private double heightCm;
    private double weightKg;
    private int careerTitles;
    private int careerWins;
    private String country;
    private int ranking;
    private Integer teamId;

    public PlayerAdminResponse(Player player) {
        this.playerId = player.getPlayerId();
        this.firstName = player.getFirstName();
        this.lastName = player.getLastName();
        this.gender = player.getGender();
        this.birthDate = player.getBirthDate();
        this.heightCm = player.getHeightCm();
        this.weightKg = player.getWeightKg();
        this.careerTitles = player.getCareerTitles();
        this.careerWins = player.getCareerWins();
        this.country = player.getCountry();
        this.ranking = player.getRanking();
        this.teamId = player.getTeamId();

        if (player.getBirthDate() != null) {
            this.age = Period.between(player.getBirthDate(), LocalDate.now()).getYears();
        }
    }

    public int getPlayerId() {return playerId;}

    public String getFirstName() {return firstName;}

    public String getLastName() {return lastName;}

    public String getGender() {return gender;}

    public LocalDate getBirthDate() {return birthDate;}

    public int getAge() {return age;}

    public double getHeightCm() {return heightCm;}

    public double getWeightKg() {return weightKg;}

    public int getCareerTitles() {return careerTitles;}

    public int getCareerWins() {return careerWins;}

    public String getCountry() {return country;}

    public int getRanking() {return ranking;}

    public Integer getTeamId() {return teamId;}
}