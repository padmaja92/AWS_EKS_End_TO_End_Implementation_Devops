package com.example.onboarding.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeekProgress {
    private Integer weekNumber;
    private List<VideoDTO> videos;
    private Integer totalVideos;
    private Integer completedVideos;
    private Double completionPercentage;
}
