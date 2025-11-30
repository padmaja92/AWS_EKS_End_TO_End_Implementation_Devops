package com.example.onboarding.service;

import com.example.onboarding.dto.VideoDTO;
import com.example.onboarding.dto.WeekProgress;
import com.example.onboarding.model.Video;
import com.example.onboarding.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoService {
    
    private final VideoRepository videoRepository;
    
    public List<WeekProgress> getAllWeeksProgress() {
        List<WeekProgress> weekProgressList = new ArrayList<>();
        
        for (int week = 1; week <= 4; week++) {
            WeekProgress weekProgress = getWeekProgress(week);
            weekProgressList.add(weekProgress);
        }
        
        return weekProgressList;
    }
    
    public WeekProgress getWeekProgress(Integer weekNumber) {
        List<Video> videos = videoRepository.findByWeekNumberOrderByVideoNumber(weekNumber);
        List<VideoDTO> videoDTOs = videos.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        long completedCount = videos.stream().filter(Video::getCompleted).count();
        int totalCount = videos.size();
        double percentage = totalCount > 0 ? (completedCount * 100.0 / totalCount) : 0.0;
        
        return new WeekProgress(
                weekNumber,
                videoDTOs,
                totalCount,
                (int) completedCount,
                Math.round(percentage * 100.0) / 100.0
        );
    }
    
    @Transactional
    public VideoDTO toggleVideoCompletion(Long videoId) {
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        
        video.setCompleted(!video.getCompleted());
        Video savedVideo = videoRepository.save(video);
        
        return convertToDTO(savedVideo);
    }
    
    public List<VideoDTO> getAllVideos() {
        return videoRepository.findAllByOrderByWeekNumberAscVideoNumberAsc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private VideoDTO convertToDTO(Video video) {
        return new VideoDTO(
                video.getId(),
                video.getWeekNumber(),
                video.getVideoNumber(),
                video.getTitle(),
                video.getGoogleDriveUrl(),
                video.getCompleted()
        );
    }
}
