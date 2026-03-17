package com.tdf.controller;

import com.tdf.entity.Rider;
import com.tdf.service.RiderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/riders")
@CrossOrigin(origins = "*")
public class RiderController {

    @Autowired
    private RiderService riderService;

    // GET /api/riders           -> all riders
    // GET /api/riders?teamId=1  -> riders from a specific team
    @GetMapping
    public List<Rider> getRiders(@RequestParam(required = false) Long teamId) {
        if (teamId != null) {
            return riderService.getRidersByTeam(teamId);
        }
        return riderService.getAllRiders();
    }

    @GetMapping("/{id}")
    public Rider getRiderById(@PathVariable Long id) {
        return riderService.getRiderById(id);
    }

    // POST /api/riders?teamId=1
    @PostMapping
    public Rider createRider(@RequestBody Rider rider, @RequestParam Long teamId) {
        return riderService.createRider(rider, teamId);
    }

    // PUT /api/riders/1?teamId=2  (teamId optional - keeps existing team if not provided)
    @PutMapping("/{id}")
    public Rider updateRider(@PathVariable Long id,
                             @RequestBody Rider rider,
                             @RequestParam(required = false) Long teamId) {
        return riderService.updateRider(id, rider, teamId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRider(@PathVariable Long id) {
        riderService.deleteRider(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/jerseys")
    public Map<String, Rider> getJerseyWinners() {
        return riderService.getJerseyWinners();
    }

    @GetMapping("/standings/teams")
    public List<Map<String, Object>> getTeamStandings() {
        return riderService.getTeamStandings();
    }

    @GetMapping("/standings/riders")
    public List<Rider> getRiderStandings() {
        return riderService.getAllRidersSortedByTime();
    }
}
