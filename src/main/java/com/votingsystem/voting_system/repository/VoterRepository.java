package com.votingsystem.voting_system.repository;

import com.votingsystem.voting_system.Entity.Vote;
import com.votingsystem.voting_system.Entity.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository extends JpaRepository<Voter,Long> {

}
