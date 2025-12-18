package com.votingsystem.voting_system.service;

import com.votingsystem.voting_system.Entity.User;
import com.votingsystem.voting_system.Entity.Vote;
import com.votingsystem.voting_system.Entity.Voter;
import com.votingsystem.voting_system.dto.VoterRegistrationDTO;
import com.votingsystem.voting_system.repository.VoterRepository;
import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VoterService {

    private final VoterRepository voterRepository;
    private final ModelMapper modelMapper;

    public VoterService(VoterRepository voterRepository, ModelMapper modelMapper) {
        this.voterRepository = voterRepository;
        this.modelMapper = modelMapper;
    }

    public Voter registerVoter(VoterRegistrationDTO voterRegistrationDTO){

        Voter voter = modelMapper.map(voterRegistrationDTO, Voter.class);
        Optional<User> findUser = userRepository.findByUserName(voterRegistrationDTO.getUsername());
        findUser.orElse(throw UsernameNotFoundException);
        Optional<Voter> findVoter = voterRepository.findByVoterIdNumber(voterRegistrationDTO.getVoterIdNumber());
        if(findVoter.isEmpty()){
            throw VoterAlreadyPresentException;
        }

        return voterRepository.save(modelMapper.map(voterRegistrationDTO,Voter.class))// save
    }

}
