package com.BWorkConnect.BackEnd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.BWorkConnect.BackEnd.model.Contact;
import com.BWorkConnect.BackEnd.service.ContactService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ContactController {

    @Autowired
    private ContactService es;

    // GET all contacts
    @GetMapping("/contact")
    public List<Contact> getAllContacts() {
        return es.getAll();
    }

    // POST add new contact
    @PostMapping("/contact")
    public ResponseEntity<Contact> addContact(@Valid @RequestBody Contact e) {
        Contact em = es.insert(e);
        return new ResponseEntity<>(em, HttpStatus.CREATED);
    }

    // DELETE contact by id
    @DeleteMapping("/contact/{conid}")
    public ResponseEntity<Void> deleteContact(@PathVariable("conid") Long conid) {
        es.delete(conid);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // PUT update contact by id
    @PutMapping("/contact/{conid}")
    public ResponseEntity<Contact> updateContact(@PathVariable("conid") Long conid,
                                                 @Valid @RequestBody Contact emp) {
        Contact em = es.update(conid, emp);
        return new ResponseEntity<>(em, HttpStatus.OK);
    }

    // GET contact by id
    @GetMapping("/contact/{conid}")
    public ResponseEntity<Contact> getContactById(@PathVariable("conid") Long conid) {
        Contact em = es.search(conid);
        return new ResponseEntity<>(em, HttpStatus.OK);
    }

    // GET contact by email
    @GetMapping("/contact/email/{email}")
    public ResponseEntity<Contact> getContactByEmail(@PathVariable("email") String email) {
        Contact em = es.searchbyemail(email);
        return new ResponseEntity<>(em, HttpStatus.OK);
    }
}
