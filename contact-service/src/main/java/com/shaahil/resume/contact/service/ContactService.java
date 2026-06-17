package com.shaahil.resume.contact.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shaahil.resume.contact.constants.ContactServiceConstants;
import com.shaahil.resume.contact.dto.ContactRequest;
import com.shaahil.resume.contact.entity.Contact;
import com.shaahil.resume.contact.entity.Outbox;
import com.shaahil.resume.contact.repository.ContactRepository;
import com.shaahil.resume.contact.repository.OutboxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactService {

    private final ContactRepository contactRepository;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;


    public Contact saveContact(ContactRequest contactRequest) {
        Contact contact = Contact.builder().email(contactRequest.getEmail()).fullName(contactRequest.getFullName()).message(contactRequest.getMessage()).
        build();
        contactRepository.save(contact);
        saveContactDataToOutbox(contact);
        return contact;
    }

    private void saveContactDataToOutbox(Contact contact) {
        try {
            String payload = objectMapper.writeValueAsString(contact);
            Outbox outbox = Outbox.builder().payload(payload)
                    .eventType(ContactServiceConstants.SAVE_CONTACT_EVENT)
                    .build();
            outboxRepository.save(outbox);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

}
