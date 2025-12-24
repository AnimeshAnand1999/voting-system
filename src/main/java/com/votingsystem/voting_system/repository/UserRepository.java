package com.votingsystem.voting_system.repository;

import com.votingsystem.voting_system.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
