package com.votingsystem.voting_system.repository;

import com.votingsystem.voting_system.Entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote,Long> {
}
