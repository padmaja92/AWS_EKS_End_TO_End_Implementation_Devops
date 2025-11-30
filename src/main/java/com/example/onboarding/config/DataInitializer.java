package com.example.onboarding.config;

import com.example.onboarding.model.Video;
import com.example.onboarding.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final VideoRepository videoRepository;
    
    @Override
    public void run(String... args) {
        // Week 1 Videos
        createVideo(1, 1, "Introduction to the Company", "https://drive.google.com/file/d/sample1");
        createVideo(1, 2, "Company Culture and Values", "https://drive.google.com/file/d/sample2");
        createVideo(1, 3, "Company Policies Overview", "https://drive.google.com/file/d/sample3");
        createVideo(1, 4, "Workplace Safety Guidelines", "https://drive.google.com/file/d/sample4");
        createVideo(1, 5, "IT Systems and Tools Introduction", "https://drive.google.com/file/d/sample5");
        createVideo(1, 6, "Email and Communication Protocols", "https://drive.google.com/file/d/sample6");
        createVideo(1, 7, "Time Tracking and Attendance", "https://drive.google.com/file/d/sample7");
        createVideo(1, 8, "Benefits and Compensation Overview", "https://drive.google.com/file/d/sample8");
        createVideo(1, 9, "Office Tour and Facilities", "https://drive.google.com/file/d/sample9");
        createVideo(1, 10, "Meet Your Team", "https://drive.google.com/file/d/sample10");
        createVideo(1, 11, "Organizational Structure", "https://drive.google.com/file/d/sample11");
        createVideo(1, 12, "Company History and Mission", "https://drive.google.com/file/d/sample12");
        createVideo(1, 13, "Code of Conduct", "https://drive.google.com/file/d/sample13");
        createVideo(1, 14, "Emergency Procedures", "https://drive.google.com/file/d/sample14");
        createVideo(1, 15, "Week 1 Wrap-up and Q&A", "https://drive.google.com/file/d/sample15");
        
        // Week 2 Videos
        createVideo(2, 1, "Role-Specific Training Introduction", "https://drive.google.com/file/d/sample16");
        createVideo(2, 2, "Product Overview - Part 1", "https://drive.google.com/file/d/sample17");
        createVideo(2, 3, "Product Overview - Part 2", "https://drive.google.com/file/d/sample18");
        createVideo(2, 4, "Service Standards and Quality", "https://drive.google.com/file/d/sample19");
        createVideo(2, 5, "Customer Service Excellence", "https://drive.google.com/file/d/sample20");
        createVideo(2, 6, "Project Management Tools", "https://drive.google.com/file/d/sample21");
        createVideo(2, 7, "Collaboration Best Practices", "https://drive.google.com/file/d/sample22");
        createVideo(2, 8, "Document Management Systems", "https://drive.google.com/file/d/sample23");
        createVideo(2, 9, "Reporting and Analytics", "https://drive.google.com/file/d/sample24");
        createVideo(2, 10, "Performance Metrics and KPIs", "https://drive.google.com/file/d/sample25");
        createVideo(2, 11, "Quality Assurance Standards", "https://drive.google.com/file/d/sample26");
        createVideo(2, 12, "Workflow and Processes", "https://drive.google.com/file/d/sample27");
        createVideo(2, 13, "Client Relationship Management", "https://drive.google.com/file/d/sample28");
        createVideo(2, 14, "Problem-Solving Techniques", "https://drive.google.com/file/d/sample29");
        createVideo(2, 15, "Week 2 Wrap-up and Assessment", "https://drive.google.com/file/d/sample30");
        
        // Week 3 Videos
        createVideo(3, 1, "Advanced Technical Training", "https://drive.google.com/file/d/sample31");
        createVideo(3, 2, "Industry Best Practices", "https://drive.google.com/file/d/sample32");
        createVideo(3, 3, "Compliance and Regulations", "https://drive.google.com/file/d/sample33");
        createVideo(3, 4, "Data Security and Privacy", "https://drive.google.com/file/d/sample34");
        createVideo(3, 5, "Risk Management", "https://drive.google.com/file/d/sample35");
        createVideo(3, 6, "Innovation and Improvement", "https://drive.google.com/file/d/sample36");
        createVideo(3, 7, "Cross-Department Collaboration", "https://drive.google.com/file/d/sample37");
        createVideo(3, 8, "Leadership and Initiative", "https://drive.google.com/file/d/sample38");
        createVideo(3, 9, "Time Management Skills", "https://drive.google.com/file/d/sample39");
        createVideo(3, 10, "Stress Management and Wellness", "https://drive.google.com/file/d/sample40");
        createVideo(3, 11, "Professional Development Opportunities", "https://drive.google.com/file/d/sample41");
        createVideo(3, 12, "Mentorship Programs", "https://drive.google.com/file/d/sample42");
        createVideo(3, 13, "Career Advancement Paths", "https://drive.google.com/file/d/sample43");
        createVideo(3, 14, "Continuous Learning Resources", "https://drive.google.com/file/d/sample44");
        createVideo(3, 15, "Week 3 Review and Feedback", "https://drive.google.com/file/d/sample45");
        
        // Week 4 Videos
        createVideo(4, 1, "Real-World Case Studies", "https://drive.google.com/file/d/sample46");
        createVideo(4, 2, "Hands-on Project - Part 1", "https://drive.google.com/file/d/sample47");
        createVideo(4, 3, "Hands-on Project - Part 2", "https://drive.google.com/file/d/sample48");
        createVideo(4, 4, "Client Presentation Skills", "https://drive.google.com/file/d/sample49");
        createVideo(4, 5, "Negotiation Techniques", "https://drive.google.com/file/d/sample50");
        createVideo(4, 6, "Conflict Resolution", "https://drive.google.com/file/d/sample51");
        createVideo(4, 7, "Team Building Activities", "https://drive.google.com/file/d/sample52");
        createVideo(4, 8, "Communication Masterclass", "https://drive.google.com/file/d/sample53");
        createVideo(4, 9, "Performance Review Process", "https://drive.google.com/file/d/sample54");
        createVideo(4, 10, "Goal Setting Workshop", "https://drive.google.com/file/d/sample55");
        createVideo(4, 11, "Future Planning and Growth", "https://drive.google.com/file/d/sample56");
        createVideo(4, 12, "Networking Within the Organization", "https://drive.google.com/file/d/sample57");
        createVideo(4, 13, "Success Stories and Testimonials", "https://drive.google.com/file/d/sample58");
        createVideo(4, 14, "Final Assessment and Certification", "https://drive.google.com/file/d/sample59");
        createVideo(4, 15, "Onboarding Completion Celebration", "https://drive.google.com/file/d/sample60");
        
        System.out.println("Database initialized with 60 videos (15 per week for 4 weeks)");
    }
    
    private void createVideo(int weekNumber, int videoNumber, String title, String url) {
        Video video = new Video();
        video.setWeekNumber(weekNumber);
        video.setVideoNumber(videoNumber);
        video.setTitle(title);
        video.setGoogleDriveUrl(url);
        video.setCompleted(false);
        videoRepository.save(video);
    }
}
