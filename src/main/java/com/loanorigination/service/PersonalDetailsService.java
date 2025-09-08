package com.loanorigination.service;

import com.loanorigination.dto.PersonalDetailsRequest;
import com.loanorigination.dto.PersonalDetailsResponse;
import com.loanorigination.entity.PersonalDetails;
import com.loanorigination.repository.PersonalDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonalDetailsService {

    @Autowired
    private PersonalDetailsRepository repository;

    public PersonalDetailsResponse saveDetails(PersonalDetailsRequest request) {
        PersonalDetails details = new PersonalDetails();
        details.setFirstName(request.getFirstName());
        details.setMiddleName(request.getMiddleName());
        details.setLastName(request.getLastName());
        details.setDob(request.getDob());
        details.setGender(request.getGender());
        details.setMaritalStatus(request.getMaritalStatus());
        details.setPhoneNumber(request.getPhoneNumber());
        details.setAlternatePhone(request.getAlternatePhone());
        details.setEmailAddress(request.getEmailAddress());
        details.setAadhaarNumber(request.getAadhaarNumber());
        details.setPanNumber(request.getPanNumber());
        details.setCurrentAddress(request.getCurrentAddress());
        details.setPermanentAddress(request.getPermanentAddress());

        PersonalDetails saved = repository.save(details);

        return mapToResponse(saved);
    }

    public List<PersonalDetailsResponse> getAllDetails() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PersonalDetailsResponse getDetailsById(Long id) {
        return repository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    private PersonalDetailsResponse mapToResponse(PersonalDetails details) {
        PersonalDetailsResponse response = new PersonalDetailsResponse();
        response.setId(details.getId());
        response.setFirstName(details.getFirstName());
        response.setMiddleName(details.getMiddleName());
        response.setLastName(details.getLastName());
        response.setDob(details.getDob());
        response.setGender(details.getGender());
        response.setMaritalStatus(details.getMaritalStatus());
        response.setPhoneNumber(details.getPhoneNumber());
        response.setAlternatePhone(details.getAlternatePhone());
        response.setEmailAddress(details.getEmailAddress());
        response.setAadhaarNumber(details.getAadhaarNumber());
        response.setPanNumber(details.getPanNumber());
        response.setCurrentAddress(details.getCurrentAddress());
        response.setPermanentAddress(details.getPermanentAddress());
        return response;
    }
}