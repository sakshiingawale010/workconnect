package com.BWorkConnect.BackEnd.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BWorkConnect.BackEnd.model.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    // Correct JPA derived query method
    List<Contact> findAllByEmail(String email);

    // Use this instead of searchbyemail
    Contact findByEmail(String email);
}
