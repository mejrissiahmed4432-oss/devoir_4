package com.ahmed.contact.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {

    private ContactDto contactDto;
    private ContactTypeDto contactTypeDto;
}
