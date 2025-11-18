package com.ahmed.contact.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ahmed.contact.dto.ContactTypeDto;

//@FeignClient(url = "http://localhost:8080", value = "contact-type")

@FeignClient(name = "CONTACTYPE")
public interface APIClient {

    @GetMapping("api/contact-types/{contacttype-code}")
    ContactTypeDto getDepByCode(@PathVariable("contacttype-code") String departmentCode
    );
}
