package com.tdf.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

@Entity
@Table(name = "rider")
public class Rider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private int age;

    private String nationality;

    // Stored as total seconds across 3 stages
    @Column(name = "total_time_seconds")
    private int totalTimeSeconds;

    @Column(name = "mountain_points")
    private int mountainPoints;

    @Column(name = "sprint_points")
    private int sprintPoints;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "team_id")
    @JsonIgnoreProperties("riders")
    private Team team;

    public Rider() {}

    public Rider(String name, int age, String nationality, int totalTimeSeconds,
                 int mountainPoints, int sprintPoints, Team team) {
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.totalTimeSeconds = totalTimeSeconds;
        this.mountainPoints = mountainPoints;
        this.sprintPoints = sprintPoints;
        this.team = team;
    }

    // Converts seconds to HH:MM:SS string for display
    public String getFormattedTime() {
        int hours = totalTimeSeconds / 3600;
        int minutes = (totalTimeSeconds % 3600) / 60;
        int seconds = totalTimeSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public int getTotalTimeSeconds() { return totalTimeSeconds; }
    public void setTotalTimeSeconds(int totalTimeSeconds) { this.totalTimeSeconds = totalTimeSeconds; }

    public int getMountainPoints() { return mountainPoints; }
    public void setMountainPoints(int mountainPoints) { this.mountainPoints = mountainPoints; }

    public int getSprintPoints() { return sprintPoints; }
    public void setSprintPoints(int sprintPoints) { this.sprintPoints = sprintPoints; }

    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }
}
