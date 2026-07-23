package com.example.week3day5_hangmingzhang.entity;

import java.time.LocalDate;

public class Player {

    private int playerId;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate birthDate;
    private double heightCm;
    private double weightKg;
    private int careerTitles;
    private int careerWins;
    private String country;
    private int ranking;
    private Integer teamId;

    public Player() {}

    public Player(int playerId, String firstName, String lastName, String gender,
            LocalDate birthDate, double heightCm, double weightKg, int careerTitles,
            int careerWins, String country, int ranking, Integer teamId) {
        this.playerId = playerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.careerTitles = careerTitles;
        this.careerWins = careerWins;
        this.country = country;
        this.ranking = ranking;
        this.teamId = teamId;
    }

    public int getPlayerId() {return playerId;}

    public void setPlayerId(int playerId) {this.playerId = playerId;}

    public String getFirstName() {return firstName;}

    public void setFirstName(String firstName) {this.firstName = firstName;}

    public String getLastName() {return lastName;}

    public void setLastName(String lastName) {this.lastName = lastName;}

    public String getGender() {return gender;}

    public void setGender(String gender) {this.gender = gender;}

    public LocalDate getBirthDate() {return birthDate;}

    public void setBirthDate(LocalDate birthDate) {this.birthDate = birthDate;}

    public double getHeightCm() {return heightCm;}

    public void setHeightCm(double heightCm) {this.heightCm = heightCm;}

    public double getWeightKg() {return weightKg;}

    public void setWeightKg(double weightKg) {this.weightKg = weightKg;}

    public int getCareerTitles() {return careerTitles;}

    public void setCareerTitles(int careerTitles) {this.careerTitles = careerTitles;}

    public int getCareerWins() {return careerWins;}

    public void setCareerWins(int careerWins) {this.careerWins = careerWins;}

    public String getCountry() {return country;}

    public void setCountry(String country) {this.country = country;}

    public int getRanking() {return ranking;}

    public void setRanking(int ranking) {this.ranking = ranking;}

    public Integer getTeamId() {return teamId;}

    public void setTeamId(Integer teamId) {this.teamId = teamId;}
}
