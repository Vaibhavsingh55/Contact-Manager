// file: ContactDAO.java
import java.util.ArrayList;
import java.util.List;

public class ContactDAO {
    private List<Contact> contacts = new ArrayList<>();

    // Add new contact
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // View all contacts
    public List<Contact> getAllContacts() {
        return contacts;
    }

    // Delete contact by ID
    public boolean deleteContact(String id) {
        return contacts.removeIf(c -> c.getId().equals(id));
    }

    // Update contact (search by ID)
    public boolean updateContact(String id, String newName, String newPhone, String newEmail) {
        for (Contact c : contacts) {
            if (c.getId().equals(id)) {
                c.setName(newName);
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                return true;
            }
        }
        return false;
    }
}
