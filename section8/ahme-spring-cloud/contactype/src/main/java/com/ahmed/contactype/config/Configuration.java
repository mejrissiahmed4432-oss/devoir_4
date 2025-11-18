package com.ahmed.contactype.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "author")
public class Configuration {

    private String name;
    private String email;
}
