package work021.service;

import org.springframework.stereotype.Service;
import work021.dto.ContactRequest;
import work021.dto.ContactResponse;
import work021.exception.ResourceNotFoundException;
import work021.model.Contact;
import work021.repository.ContactRepository;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<ContactResponse> getAllContacts() {
        return contactRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ContactResponse getContactById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
        return toResponse(contact);
    }

    public ContactResponse createContact(ContactRequest request) {
        Contact contact = new Contact(
                request.getFirstName(),
                request.getLastName(),
                request.getPhoneNumber(),
                request.getEmail()
        );
        return toResponse(contactRepository.save(contact));
    }

    public ContactResponse updateContact(Long id, ContactRequest request) {
        Contact existing = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));

        existing.setFirstName(request.getFirstName());
        existing.setLastName(request.getLastName());
        existing.setPhoneNumber(request.getPhoneNumber());
        existing.setEmail(request.getEmail());

        return toResponse(contactRepository.save(existing));
    }

    private ContactResponse toResponse(Contact contact) {
        return new ContactResponse(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getPhoneNumber(),
                contact.getEmail()
        );
    }
}