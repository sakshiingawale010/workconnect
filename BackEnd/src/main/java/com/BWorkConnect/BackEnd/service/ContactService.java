package com.BWorkConnect.BackEnd.service;

import java.util.List;
import com.BWorkConnect.BackEnd.model.Contact;

public interface ContactService {
    Contact insert(Contact con);
    void delete(Long conid);
    Contact update(Long conid, Contact con);
    Contact search(Long conid);
    List<Contact> getAll();
    Contact searchbyemail(String email);
}
