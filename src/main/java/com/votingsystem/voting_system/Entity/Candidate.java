package com.votingsystem.voting_system.Entity;




import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "candidates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String party;
    @Column(length = 2000)
    private String description;
    @ManyToOne
    @JoinColumn(name = "election_id", nullable = false)
    private Election election;
    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL)
    private List<Vote> votes = new ArrayList<>();
}