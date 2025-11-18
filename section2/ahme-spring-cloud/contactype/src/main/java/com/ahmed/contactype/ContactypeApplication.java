package com.ahmed.contactype;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ahmed.contactype.entities.ContactType;
import com.ahmed.contactype.repos.ContactTypeRepo;

@SpringBootApplication
public class ContactypeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContactypeApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ContactTypeRepo contactTypeRepo) {
        return args -> {
            contactTypeRepo.save(ContactType.builder()
                    .name("Family")
                    .contCode("fm")
                    .build());
            contactTypeRepo.save(ContactType.builder()
                    .name("Fiend")
                    .contCode("fr")
                    .build());
        };
    }

}
