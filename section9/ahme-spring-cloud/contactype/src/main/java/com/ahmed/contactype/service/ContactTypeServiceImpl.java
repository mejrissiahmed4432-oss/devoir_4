package com.ahmed.contactype.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmed.contactype.dto.ContactTypeDto;
import com.ahmed.contactype.entities.ContactType;
import com.ahmed.contactype.repos.ContactTypeRepo;

@Service
public class ContactTypeServiceImpl implements ContactTypeService {

    @Autowired
    ContactTypeRepo contactTypeRepo;

    @Override
    public ContactTypeDto getContactTypeByCode(String code) {
        ContactType cont = contactTypeRepo.findByContCode(code);
        ContactTypeDto contdto = new ContactTypeDto(
                cont.getId(),
                cont.getName(),
                cont.getContCode()
        );
        return contdto;
    }

}
