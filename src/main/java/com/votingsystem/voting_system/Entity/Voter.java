package com.votingsystem.voting_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "voters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
    @Column(unique = true, nullable = false)
    private String voterIdNumber;
    @Column(nullable = false)
    private LocalDateTime registeredAt;
    @OneToMany(mappedBy = "voter", cascade = CascadeType.ALL)
    private List<Vote> votes = new ArrayList<>();
}