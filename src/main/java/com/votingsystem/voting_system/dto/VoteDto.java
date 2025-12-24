package com.votingsystem.voting_system.dto;

import java.time.LocalDateTime;

public class VoteDto {
    private Long voterId;
    private Long candidateId;
    private LocalDateTime votedAt;
}
