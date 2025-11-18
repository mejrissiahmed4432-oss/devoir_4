package com.ahmed.contactype.restControllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmed.contactype.config.Configuration;
import com.ahmed.contactype.dto.ContactTypeDto;
import com.ahmed.contactype.service.ContactTypeService;

import lombok.AllArgsConstructor;

@RestController

@RequestMapping("/api/contact-types")

public class ContactTypeController {

    private ContactTypeService contactTypeService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    Configuration configuration;

    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName() + " " + configuration.getEmail());
    }

    @GetMapping("/version")
    public ResponseEntity<String> version() {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    public ContactTypeController(ContactTypeService contactTypeService) {
        this.contactTypeService = contactTypeService;
    }

    @GetMapping("{code}")
    public ResponseEntity<ContactTypeDto> getDepByCode(@PathVariable("code") String code) {
        return new ResponseEntity<ContactTypeDto>(
                contactTypeService.getContactTypeByCode(code),
                HttpStatus.OK);
    }

}
