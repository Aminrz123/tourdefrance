package com.tdf;

import com.tdf.entity.Rider;
import com.tdf.entity.Team;
import com.tdf.repository.RiderRepository;
import com.tdf.repository.TeamRepository;
import com.tdf.service.RiderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RiderServiceTest {

    @Mock
    private RiderRepository riderRepository;

    @Mock
    private TeamRepository teamRepository;

    @InjectMocks
    private RiderService riderService;

    private Team team;
    private Rider rider1;
    private Rider rider2;
    private Rider rider3;

    @BeforeEach
    void setUp() {
        team = new Team("Jumbo-Visma", "Netherlands");
        team.setId(1L);

        rider1 = new Rider("Jonas Vingegaard", 25, "Denmark", 14560, 3, 20, team);
        rider1.setId(1L);

        rider2 = new Rider("Wout van Aert", 27, "Belgium", 14580, 2, 50, team);
        rider2.setId(2L);

        rider3 = new Rider("Tadej Pogacar", 23, "Slovenia", 14555, 4, 30, team);
        rider3.setId(3L);
    }

    @Test
    void getAllRiders_returnsAllRiders() {
        when(riderRepository.findAll()).thenReturn(Arrays.asList(rider1, rider2, rider3));

        List<Rider> result = riderService.getAllRiders();

        assertEquals(3, result.size());
        verify(riderRepository, times(1)).findAll();
    }

    @Test
    void getRidersByTeam_returnsCorrectRiders() {
        when(riderRepository.findByTeamId(1L)).thenReturn(Arrays.asList(rider1, rider2));

        List<Rider> result = riderService.getRidersByTeam(1L);

        assertEquals(2, result.size());
        assertEquals("Jonas Vingegaard", result.get(0).getName());
    }

    @Test
    void getRiderById_returnsRider() {
        when(riderRepository.findById(1L)).thenReturn(Optional.of(rider1));

        Rider result = riderService.getRiderById(1L);

        assertEquals("Jonas Vingegaard", result.getName());
        assertEquals(25, result.getAge());
    }

    @Test
    void createRider_savesAndReturnsRider() {
        Rider newRider = new Rider("New Rider", 24, "France", 15000, 1, 10, null);
        when(teamRepository.findById(1L)).thenReturn(Optional.of(team));
        when(riderRepository.save(newRider)).thenReturn(newRider);

        Rider result = riderService.createRider(newRider, 1L);

        assertNotNull(result.getTeam());
        assertEquals("Jumbo-Visma", result.getTeam().getName());
        verify(riderRepository, times(1)).save(newRider);
    }

    @Test
    void deleteRider_deletesRider() {
        when(riderRepository.findById(1L)).thenReturn(Optional.of(rider1));

        riderService.deleteRider(1L);

        verify(riderRepository, times(1)).delete(rider1);
    }

    @Test
    void getJerseyWinners_yellowJerseyIsFastestRider() {
        // rider3 has lowest time (14555)
        when(riderRepository.findAllByOrderByTotalTimeSecondsAsc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));
        when(riderRepository.findByAgeLessThanOrderByTotalTimeSecondsAsc(26))
                .thenReturn(Arrays.asList(rider3, rider1));
        when(riderRepository.findAllByOrderBySprintPointsDesc())
                .thenReturn(Arrays.asList(rider2, rider3, rider1));
        when(riderRepository.findAllByOrderByMountainPointsDesc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));

        Map<String, Rider> jerseys = riderService.getJerseyWinners();

        assertEquals("Tadej Pogacar", jerseys.get("yellow").getName());
    }

    @Test
    void getJerseyWinners_whiteJerseyIsYoungestFastestRider() {
        // rider3 (age 23) and rider1 (age 25) are under 26; rider3 is faster
        when(riderRepository.findAllByOrderByTotalTimeSecondsAsc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));
        when(riderRepository.findByAgeLessThanOrderByTotalTimeSecondsAsc(26))
                .thenReturn(Arrays.asList(rider3, rider1));
        when(riderRepository.findAllByOrderBySprintPointsDesc())
                .thenReturn(Arrays.asList(rider2, rider3, rider1));
        when(riderRepository.findAllByOrderByMountainPointsDesc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));

        Map<String, Rider> jerseys = riderService.getJerseyWinners();

        assertEquals("Tadej Pogacar", jerseys.get("white").getName());
        assertTrue(jerseys.get("white").getAge() < 26);
    }

    @Test
    void getJerseyWinners_greenJerseyHasMostSprintPoints() {
        // rider2 has 50 sprint points
        when(riderRepository.findAllByOrderByTotalTimeSecondsAsc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));
        when(riderRepository.findByAgeLessThanOrderByTotalTimeSecondsAsc(26))
                .thenReturn(Arrays.asList(rider3, rider1));
        when(riderRepository.findAllByOrderBySprintPointsDesc())
                .thenReturn(Arrays.asList(rider2, rider3, rider1));
        when(riderRepository.findAllByOrderByMountainPointsDesc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));

        Map<String, Rider> jerseys = riderService.getJerseyWinners();

        assertEquals("Wout van Aert", jerseys.get("green").getName());
        assertEquals(50, jerseys.get("green").getSprintPoints());
    }

    @Test
    void getJerseyWinners_polkaDotJerseyHasMostMountainPoints() {
        // rider3 has 4 mountain points
        when(riderRepository.findAllByOrderByTotalTimeSecondsAsc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));
        when(riderRepository.findByAgeLessThanOrderByTotalTimeSecondsAsc(26))
                .thenReturn(Arrays.asList(rider3, rider1));
        when(riderRepository.findAllByOrderBySprintPointsDesc())
                .thenReturn(Arrays.asList(rider2, rider3, rider1));
        when(riderRepository.findAllByOrderByMountainPointsDesc())
                .thenReturn(Arrays.asList(rider3, rider1, rider2));

        Map<String, Rider> jerseys = riderService.getJerseyWinners();

        assertEquals("Tadej Pogacar", jerseys.get("polkaDot").getName());
        assertEquals(4, jerseys.get("polkaDot").getMountainPoints());
    }

    @Test
    void formattedTime_convertsSecondsCorrectly() {
        // 14560 seconds = 4h 2m 40s
        assertEquals("04:02:40", rider1.getFormattedTime());
    }
}
