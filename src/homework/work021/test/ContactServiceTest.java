package work021.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import work021.dto.ContactRequest;
import work021.dto.ContactResponse;
import work021.exception.ResourceNotFoundException;
import work021.model.Contact;
import work021.repository.ContactRepository;
import work021.service.ContactService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactService contactService;

    @Test
    void getAllContacts_shouldReturnList() {
        Contact c = new Contact("John", "Doe", "123", "john@example.com");
        c.setId(1L);
        when(contactRepository.findAll()).thenReturn(List.of(c));

        List<ContactResponse> result = contactService.getAllContacts();

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }

    @Test
    void getContactById_whenFound_shouldReturnContact() {
        Contact c = new Contact("John", "Doe", "123", "john@example.com");
        c.setId(1L);
        when(contactRepository.findById(1L)).thenReturn(Optional.of(c));

        ContactResponse r = contactService.getContactById(1L);
        assertEquals("john@example.com", r.getEmail());
    }

    @Test
    void getContactById_whenNotFound_shouldThrow() {
        when(contactRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> contactService.getContactById(99L));
    }

    @Test
    void createContact_shouldSaveAndReturn() {
        ContactRequest req = new ContactRequest();
        req.setFirstName("Jane");
        req.setLastName("Smith");
        req.setPhoneNumber("456");
        req.setEmail("jane@example.com");

        Contact saved = new Contact("Jane", "Smith", "456", "jane@example.com");
        saved.setId(2L);
        when(contactRepository.save(any(Contact.class))).thenReturn(saved);

        ContactResponse r = contactService.createContact(req);
        assertEquals(2L, r.getId());
        assertEquals("Jane", r.getFirstName());
    }

    @Test
    void updateContact_whenExists_shouldUpdateAndReturn() {
        Contact existing = new Contact("Old", "Name", "111", "old@example.com");
        existing.setId(1L);

        ContactRequest req = new ContactRequest();
        req.setFirstName("New");
        req.setLastName("Name");
        req.setPhoneNumber("222");
        req.setEmail("new@example.com");

        when(contactRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(contactRepository.save(any(Contact.class))).thenAnswer(inv -> inv.getArgument(0));

        ContactResponse r = contactService.updateContact(1L, req);
        assertEquals("New", r.getFirstName());
        assertEquals("new@example.com", r.getEmail());
    }

    @Test
    void updateContact_whenNotFound_shouldThrow() {
        when(contactRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,
                () -> contactService.updateContact(99L, new ContactRequest()));
    }
}