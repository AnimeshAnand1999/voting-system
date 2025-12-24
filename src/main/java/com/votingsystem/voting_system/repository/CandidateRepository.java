package com.votingsystem.voting_system.repository;

import com.votingsystem.voting_system.Entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {

    public Candidate createCandidate(Candidate candidate);
}
