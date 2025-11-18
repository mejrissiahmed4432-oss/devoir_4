package com.ahmed.contactype.restControllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmed.contactype.dto.ContactTypeDto;
import com.ahmed.contactype.service.ContactTypeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/contact-types")
@AllArgsConstructor
public class ContactTypeController {

    private ContactTypeService contactTypeService;

    @GetMapping("{code}")
    public ResponseEntity<ContactTypeDto> getDepByCode(@PathVariable("code") String code) {
        return new ResponseEntity<ContactTypeDto>(
                contactTypeService.getContactTypeByCode(code),
                HttpStatus.OK);
    }

    

    }
