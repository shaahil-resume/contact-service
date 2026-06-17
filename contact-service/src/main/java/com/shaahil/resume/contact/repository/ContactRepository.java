package com.shaahil.resume.contact.repository;

import com.shaahil.resume.contact.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
