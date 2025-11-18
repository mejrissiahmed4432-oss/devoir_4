package com.ahmed.contact.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ahmed.contact.entities.Contact;

public interface ContactRepo extends JpaRepository<Contact, Long> {

}
