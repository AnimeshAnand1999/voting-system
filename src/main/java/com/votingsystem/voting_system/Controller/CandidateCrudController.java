package com.votingsystem.voting_system.Controller;

import com.votingsystem.voting_system.Entity.Candidate;
import com.votingsystem.voting_system.dto.CandidateDto;
import com.votingsystem.voting_system.utility.ModelMapperConfig;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CandidateCrudController {
    CandidateService candidateService;
    ModelMapperConfig modelMapperConfig;
    public Candidate createCandidate(CandidateDto candidateDto){

        Candidate newCandidate = new Candidate(candidateDto.getName(),candidateDto.getDescription(),candidateDto.getName(),candidateDto.getElectionId(),candidateDto.getParty());


    }
}
