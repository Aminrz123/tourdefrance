package com.tdf.repository;

import com.tdf.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RiderRepository extends JpaRepository<Rider, Long> {

    List<Rider> findByTeamId(Long teamId);

    List<Rider> findAllByOrderByTotalTimeSecondsAsc();

    List<Rider> findByAgeLessThanOrderByTotalTimeSecondsAsc(int age);

    List<Rider> findAllByOrderBySprintPointsDesc();

    List<Rider> findAllByOrderByMountainPointsDesc();

    // All riders sorted by time for opgave D
    @Query("SELECT r FROM Rider r ORDER BY r.totalTimeSeconds ASC")
    List<Rider> findAllSortedByTime();
}
