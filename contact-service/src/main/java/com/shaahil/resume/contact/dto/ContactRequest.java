package com.shaahil.resume.contact.dto;

import lombok.Data;

@Data
public class ContactRequest {

    private String fullName;
    private String email;
    private String message;
}
