
package work021.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import work021.controller.ContactController;
import work021.dto.ContactResponse;
import work021.exception.ResourceNotFoundException;
import work021.service.ContactService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ContactController.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ContactService contactService;

    @Test
    void getAllContacts_shouldReturnList() throws Exception {
        ContactResponse contact = new ContactResponse(
                1L, "John", "Doe", "+123", "john@example.com"
        );

        when(contactService.getAllContacts())
                .thenReturn(List.of(contact));

        mockMvc.perform(get("/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("John"));
    }

    @Test
    void getContactById_shouldReturnContact() throws Exception {
        ContactResponse contact = new ContactResponse(
                1L, "John", "Doe", "+123", "john@example.com"
        );

        when(contactService.getContactById(1L))
                .thenReturn(contact);

        mockMvc.perform(get("/contact/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }

    @Test
    void getContactById_whenNotFound_shouldReturn404() throws Exception {
        when(contactService.getContactById(99L))
                .thenThrow(new ResourceNotFoundException(
                        "Contact not found with id: 99"
                ));

        mockMvc.perform(get("/contact/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void createContact_shouldReturnCreated() throws Exception {
        ContactResponse response = new ContactResponse(
                2L, "Jane", "Smith", "+987", "jane@example.com"
        );

        when(contactService.createContact(any()))
                .thenReturn(response);

        String body = """
                {
                  "firstName": "Jane",
                  "lastName": "Smith",
                  "phoneNumber": "+987",
                  "email": "jane@example.com"
                }
                """;

        mockMvc.perform(post("/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2));
    }

    @Test
    void createContact_withInvalidEmail_shouldReturn400() throws Exception {
        String body = """
                {
                  "firstName": "Bad",
                  "lastName": "Email",
                  "phoneNumber": "123",
                  "email": "not-an-email"
                }
                """;

        mockMvc.perform(post("/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    void updateContact_shouldReturnUpdated() throws Exception {
        ContactResponse response = new ContactResponse(
                1L, "Updated", "Name", "+111", "updated@example.com"
        );

        when(contactService.updateContact(eq(1L), any()))
                .thenReturn(response);

        String body = """
                {
                  "firstName": "Updated",
                  "lastName": "Name",
                  "phoneNumber": "+111",
                  "email": "updated@example.com"
                }
                """;

        mockMvc.perform(put("/contacts/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Updated"));
    }
}
