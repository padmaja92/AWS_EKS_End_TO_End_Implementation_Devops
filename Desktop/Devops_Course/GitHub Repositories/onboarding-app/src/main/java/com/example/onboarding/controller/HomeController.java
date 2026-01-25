package com.example.onboarding.controller;

import com.example.onboarding.dto.WeekProgress;
import com.example.onboarding.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    
    private final VideoService videoService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<WeekProgress> weeksProgress = videoService.getAllWeeksProgress();
        model.addAttribute("weeksProgress", weeksProgress);
        return "index";
    }
}
