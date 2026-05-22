package com.hrapp.cts.ssa.services;

import java.util.List;

import com.hrapp.cts.ssa.entities.Contact;
import com.hrapp.cts.ssa.exceptions.ResourceNotFoundException;
import com.hrapp.cts.ssa.repos.ContactRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepo contactRepo;
    @Override
    public Contact add(Contact contact) {
        return contactRepo.save(contact);
    }

    @Override
    public void deleteById(int contactId) throws ResourceNotFoundException {
        if(!contactRepo.existsById(contactId)) {
            throw new ResourceNotFoundException("the requested record is not found and thus cannot be deleted");
        }
        contactRepo.deleteById(contactId);
    }

    @Override
    public Contact getById(int contactId) {
        return contactRepo.findById(contactId).orElse(null);
    }

    @Override
    public List<Contact> getAll() {
        return contactRepo.findAll();
    }

    @Override
    public Contact update(Contact contact) {
        if(contactRepo.existsById(contact.getContactId())) {
            contact = contactRepo.save(contact);
        }
        return contact;
    }
}