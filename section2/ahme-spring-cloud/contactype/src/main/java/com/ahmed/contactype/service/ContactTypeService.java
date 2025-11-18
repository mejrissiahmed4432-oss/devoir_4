package com.ahmed.contactype.service;

import com.ahmed.contactype.dto.ContactTypeDto;

public interface ContactTypeService {

    ContactTypeDto  getContactTypeByCode(String code);
}
