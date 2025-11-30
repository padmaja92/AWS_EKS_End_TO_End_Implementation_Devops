package com.example.onboarding.controller;

import com.example.onboarding.dto.VideoDTO;
import com.example.onboarding.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {
    
    private final VideoService videoService;
    
    @PostMapping("/{id}/toggle")
    public ResponseEntity<VideoDTO> toggleVideoCompletion(@PathVariable Long id) {
        VideoDTO video = videoService.toggleVideoCompletion(id);
        return ResponseEntity.ok(video);
    }
}
