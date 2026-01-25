package com.example.onboarding.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoDTO {
    private Long id;
    private Integer weekNumber;
    private Integer videoNumber;
    private String title;
    private String googleDriveUrl;
    private Boolean completed;
}
