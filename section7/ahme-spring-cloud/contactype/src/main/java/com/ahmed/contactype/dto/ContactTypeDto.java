package com.ahmed.contactype.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactTypeDto {

    private Long id;
    private String typeName;
    private String ContCode;

}
