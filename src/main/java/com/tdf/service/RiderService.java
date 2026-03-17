package com.tdf.service;

import com.tdf.entity.Rider;
import com.tdf.entity.Team;
import com.tdf.repository.RiderRepository;
import com.tdf.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RiderService {

    @Autowired
    private RiderRepository riderRepository;

    @Autowired
    private TeamRepository teamRepository;

    public List<Rider> getAllRiders() {
        return riderRepository.findAll();
    }

    public List<Rider> getRidersByTeam(Long teamId) {
        return riderRepository.findByTeamId(teamId);
    }

    public Rider getRiderById(Long id) {
        return riderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rider not found"));
    }

    public Rider createRider(Rider rider, Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
        rider.setTeam(team);
        return riderRepository.save(rider);
    }

    public Rider updateRider(Long id, Rider updatedRider, Long teamId) {
        Rider existing = getRiderById(id);
        existing.setName(updatedRider.getName());
        existing.setAge(updatedRider.getAge());
        existing.setNationality(updatedRider.getNationality());
        existing.setTotalTimeSeconds(updatedRider.getTotalTimeSeconds());
        existing.setMountainPoints(updatedRider.getMountainPoints());
        existing.setSprintPoints(updatedRider.getSprintPoints());
        if (teamId != null) {
            Team team = teamRepository.findById(teamId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
            existing.setTeam(team);
        }
        return riderRepository.save(existing);
    }

    public void deleteRider(Long id) {
        riderRepository.delete(getRiderById(id));
    }

    // Returns a map with keys: yellow, white, green, polkaDot -> each a Rider
    public Map<String, Rider> getJerseyWinners() {
        Map<String, Rider> jerseys = new HashMap<>();

        List<Rider> byTime = riderRepository.findAllByOrderByTotalTimeSecondsAsc();
        if (!byTime.isEmpty()) jerseys.put("yellow", byTime.get(0));

        List<Rider> youngByTime = riderRepository.findByAgeLessThanOrderByTotalTimeSecondsAsc(26);
        if (!youngByTime.isEmpty()) jerseys.put("white", youngByTime.get(0));

        List<Rider> bySprint = riderRepository.findAllByOrderBySprintPointsDesc();
        if (!bySprint.isEmpty()) jerseys.put("green", bySprint.get(0));

        List<Rider> byMountain = riderRepository.findAllByOrderByMountainPointsDesc();
        if (!byMountain.isEmpty()) jerseys.put("polkaDot", byMountain.get(0));

        return jerseys;
    }

    // Returns a list of maps, each with teamName, country, totalTimeSeconds
    // Sorted by best (lowest) combined time of the 5 fastest riders per team
    public List<Map<String, Object>> getTeamStandings() {
        List<Team> teams = teamRepository.findAll();

        List<Map<String, Object>> standings = new ArrayList<>();
        for (Team team : teams) {
            List<Rider> riders = riderRepository.findByTeamId(team.getId());
            long totalTime = riders.stream()
                    .sorted(Comparator.comparingInt(Rider::getTotalTimeSeconds))
                    .limit(5)
                    .mapToLong(Rider::getTotalTimeSeconds)
                    .sum();

            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("teamId", team.getId());
            entry.put("teamName", team.getName());
            entry.put("country", team.getCountry());
            entry.put("totalTimeSeconds", totalTime);
            standings.add(entry);
        }

        standings.sort(Comparator.comparingLong(e -> (long) e.get("totalTimeSeconds")));
        return standings;
    }

    public List<Rider> getAllRidersSortedByTime() {
        return riderRepository.findAllSortedByTime();
    }
}
