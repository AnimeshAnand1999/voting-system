package com.votingsystem.voting_system.dto;

import com.votingsystem.voting_system.Entity.ElectionStatus;

import java.time.LocalDateTime;

public class ElectionDto {
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private ElectionStatus status;

}
