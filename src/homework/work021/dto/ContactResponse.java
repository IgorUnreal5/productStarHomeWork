package work021.dto;

public class ContactResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;

    public ContactResponse() {}

    public ContactResponse(Long id, String firstName, String lastName, String phoneNumber, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}