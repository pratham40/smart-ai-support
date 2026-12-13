package com.example.aihelpdesk.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String summary;


    private String category;

    @Column(unique = true)
    private String username;

    @Column
    private String description;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDateTime createdOn;

    private LocalDateTime updatedBy;

    @Enumerated(EnumType.STRING)
    private Status status;

    @PrePersist
    void preSave(){
        if (this.createdOn==null){
            this.createdOn=LocalDateTime.now();
        }
        this.updatedBy= LocalDateTime.now();
    }

    @PreUpdate
    void preUpdate(){
        this.updatedBy= LocalDateTime.now();
    }
}
