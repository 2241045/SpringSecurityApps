package com.hrapp.cts.ssa.services;

import com.hrapp.cts.ssa.entities.Contact;
import com.hrapp.cts.ssa.exceptions.ResourceNotFoundException;

import java.util.List;

public interface ContactService {
    Contact add(Contact contact);

    Contact update(Contact contact);

    void deleteById(int contactId) throws ResourceNotFoundException;

    Contact getById(int contactId);

    List<Contact> getAll();
}
