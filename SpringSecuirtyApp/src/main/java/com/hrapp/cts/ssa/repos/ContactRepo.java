package com.hrapp.cts.ssa.repos;

import com.hrapp.cts.ssa.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepo extends JpaRepository<Contact, Integer> {
}
