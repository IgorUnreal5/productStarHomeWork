
package work021.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import work021.dto.ContactRequest;
import work021.dto.ContactResponse;
import work021.service.ContactService;

import java.util.List;

@RestController
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    // GET /contacts
    @GetMapping("/contacts")
    public ResponseEntity<List<ContactResponse>> getAllContacts() {
        return ResponseEntity.ok(contactService.getAllContacts());
    }

    // GET /contact/{contactId}
    @GetMapping("/contact/{contactId}")
    public ResponseEntity<ContactResponse> getContactById(
            @PathVariable("contactId") Long contactId) {

        return ResponseEntity.ok(contactService.getContactById(contactId));
    }

    // POST /contacts
    @PostMapping("/contacts")
    public ResponseEntity<ContactResponse> createContact(
            @Valid @RequestBody ContactRequest request) {

        ContactResponse created = contactService.createContact(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    // PUT /contacts/{contactId}
    @PutMapping("/contacts/{contactId}")
    public ResponseEntity<ContactResponse> updateContact(
            @PathVariable("contactId") Long contactId,
            @Valid @RequestBody ContactRequest request) {

        return ResponseEntity.ok(
                contactService.updateContact(contactId, request)
        );
    }
}
