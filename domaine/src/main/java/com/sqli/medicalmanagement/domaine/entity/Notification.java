package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String type;
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    private LocalDateTime time;
    private boolean isNew;

    public Notification(User user, String type, String title, String description, LocalDateTime time, boolean isNew) {
        this.user = user;
        this.type = type;
        this.title = title;
        this.description = description;
        this.time = time;
        this.isNew = isNew;
    }
}
