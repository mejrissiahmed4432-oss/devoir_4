package com.ahmed.contact.service;

import org.springframework.stereotype.Service;

import com.ahmed.contact.dto.ContactDto;
import com.ahmed.contact.entities.Contact;
import com.ahmed.contact.repos.ContactRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service

public class ContactServiceImp implements ContactService {

    private ContactRepo contactRepo;

   

    @Override
    public ContactDto getContactById(Long id) {

         Contact contact = contactRepo.findById(id).get();
        return new ContactDto(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail()
        );
    }

}
