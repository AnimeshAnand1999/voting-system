package com.votingsystem.voting_system.dto;

import lombok.Data;

@Data
public class CandidateDto {
    private String name;
    private String party;
    private String description;
    private Long electionId;
}
