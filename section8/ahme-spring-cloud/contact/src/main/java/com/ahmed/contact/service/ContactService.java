package com.ahmed.contact.service;

import com.ahmed.contact.dto.APIResponseDto;

public interface ContactService {

    APIResponseDto  getContactById(Long id);

}
