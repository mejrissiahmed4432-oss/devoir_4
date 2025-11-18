package com.ahmed.contact.restControllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmed.contact.dto.APIResponseDto;
import com.ahmed.contact.dto.ContactDto;
import com.ahmed.contact.service.ContactService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/contacts")
@AllArgsConstructor
public class ContactController {

    private ContactService contactService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getContactById(@PathVariable("id") Long id) {

        return new ResponseEntity<APIResponseDto>(contactService.getContactById(id), HttpStatus.OK);
    }

}
