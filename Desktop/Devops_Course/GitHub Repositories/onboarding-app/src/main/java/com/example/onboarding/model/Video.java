package com.example.onboarding.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Integer weekNumber;
    
    @Column(nullable = false)
    private Integer videoNumber;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false, length = 500)
    private String googleDriveUrl;
    
    @Column(nullable = false)
    private Boolean completed = false;
}
