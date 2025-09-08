package com.loanorigination.controller;

import com.loanorigination.dto.PersonalDetailsRequest;
import com.loanorigination.dto.PersonalDetailsResponse;
import com.loanorigination.service.PersonalDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personal-details")
public class PersonalDetailsController {

    @Autowired
    private PersonalDetailsService service;

    @PostMapping
    public PersonalDetailsResponse saveDetails(@RequestBody PersonalDetailsRequest request) {
        return service.saveDetails(request);
    }

    @GetMapping
    public List<PersonalDetailsResponse> getAllDetails() {
        return service.getAllDetails();
    }

    @GetMapping("/{id}")
    public PersonalDetailsResponse getDetailsById(@PathVariable Long id) {
        return service.getDetailsById(id);
    }
}

