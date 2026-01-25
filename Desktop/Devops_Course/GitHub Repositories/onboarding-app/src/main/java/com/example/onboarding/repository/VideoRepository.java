package com.example.onboarding.repository;

import com.example.onboarding.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByWeekNumberOrderByVideoNumber(Integer weekNumber);
    List<Video> findAllByOrderByWeekNumberAscVideoNumberAsc();
    Long countByWeekNumberAndCompleted(Integer weekNumber, Boolean completed);
    Long countByWeekNumber(Integer weekNumber);
}
