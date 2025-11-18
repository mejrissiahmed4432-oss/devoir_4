package com.ahmed.contactype.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ahmed.contactype.entities.ContactType;

public interface ContactTypeRepo extends JpaRepository<ContactType,Long> 
{
    ContactType findByContCode(String code);
}
