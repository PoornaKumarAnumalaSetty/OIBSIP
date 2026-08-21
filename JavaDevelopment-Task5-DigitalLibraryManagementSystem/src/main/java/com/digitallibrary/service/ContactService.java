package com.digitallibrary.service;

import com.digitallibrary.dto.ContactRequest;
import com.digitallibrary.entity.ContactMessage;
import com.digitallibrary.exception.ResourceNotFoundException;
import com.digitallibrary.repository.ContactRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ContactService {
    private final ContactRepository messages;

    public ContactService(ContactRepository m) {
        messages = m;
    }

    public ContactMessage create(ContactRequest r) {
        ContactMessage m = new ContactMessage();
        m.setName(r.name());
        m.setEmail(r.email());
        m.setSubject(r.subject());
        m.setMessage(r.message());
        return messages.save(m);
    }

    public List<ContactMessage> all() {
        return messages.findAllByOrderByCreatedAtDesc();
    }

    public ContactMessage read(Long id) {
        ContactMessage m = messages.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found"));
        m.setStatus(ContactMessage.Status.READ);
        return messages.save(m);
    }
}
