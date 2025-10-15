package com.BWorkConnect.BackEnd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BWorkConnect.BackEnd.Repository.ContactRepository;
import com.BWorkConnect.BackEnd.exception.ResourceNotFoundException;
import com.BWorkConnect.BackEnd.model.Contact;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository conrepo;

    @Override
    public Contact insert(Contact con) {
        return conrepo.save(con);
    }

    @Override
    public void delete(Long conid) {
        Contact cnt = conrepo.findById(conid)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id " + conid));
        conrepo.deleteById(conid);
    }

    @Override
    public Contact update(Long conid, Contact con) {
        Contact cn = conrepo.findById(conid)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id " + conid));

        cn.setName(con.getName());
        cn.setEmail(con.getEmail());
        cn.setSubject(con.getSubject());
        cn.setMessage(con.getMessage());

        return conrepo.save(cn);
    }

    @Override
    public Contact search(Long conid) {
        return conrepo.findById(conid)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id " + conid));
    }

    @Override
    public List<Contact> getAll() {
        return conrepo.findAll();
    }

    @Override
    public Contact searchbyemail(String email) {
        // Use the corrected repository method
        return conrepo.findByEmail(email);
    }
}
