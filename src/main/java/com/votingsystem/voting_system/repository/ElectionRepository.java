package com.votingsystem.voting_system.repository;

import com.votingsystem.voting_system.Entity.Election;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectionRepository extends JpaRepository<Election,Long> {
}
