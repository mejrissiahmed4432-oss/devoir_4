package com.ahmed.contact.service;

import org.springframework.stereotype.Service;

import com.ahmed.contact.dto.APIResponseDto;
import com.ahmed.contact.dto.ContactDto;
import com.ahmed.contact.dto.ContactTypeDto;
import com.ahmed.contact.entities.Contact;
import com.ahmed.contact.repos.ContactRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service

public class ContactServiceImp implements ContactService {

    private ContactRepo contactRepo;

    private APIClient apiClient;

    //private WebClient webClient;
    @Override
    public APIResponseDto getContactById(Long id) {

        Contact contact = contactRepo.findById(id).get();

        // ContactTypeDto contactTypeDto = webClient.get()
        //         .uri("http://localhost:8080/api/contact-types/"
        //                 + contact.getContCode())
        //         .retrieve()
        //         .bodyToMono(ContactTypeDto.class)
        //         .block();
        ContactTypeDto contactTypeDto = apiClient.getDepByCode(contact.getContCode());

        ContactDto contactDto = new ContactDto(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getContCode(),
                 contactTypeDto.getTypeName() 
               
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setContactDto(contactDto);
        apiResponseDto.setContactTypeDto(contactTypeDto);
        return apiResponseDto;
    }

}
