package com.ahmed.contact;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ahmed.contact.entities.Contact;
import com.ahmed.contact.repos.ContactRepo;

@SpringBootApplication
public class ContactApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContactApplication.class, args);
	}

	@Bean
CommandLineRunner commandLineRunner(ContactRepo contactRepo) {
    return args -> {
        contactRepo.save(Contact.builder()
                .firstName("Ahmed")
                .lastName("Mejrissi")
                .email("ahmed@example.com")
                .build());

        contactRepo.save(Contact.builder()
                .firstName("Sara")
                .lastName("Ben Ali")
                .email("sara@example.com")
                .build());
    };
}


}
