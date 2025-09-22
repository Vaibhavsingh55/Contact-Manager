// ContactManager.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
/**
 * ContactManager manages a list of Contact objects in memory.
 */
public class ContactManager {
    private List<Contact> contacts;

    // Constructor
    public ContactManager() {
        this.contacts = new ArrayList<>();
    }

    // Add a new contact
    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("✅ Contact added: " + contact.getFullName());
    }

    // View all contacts
    public void viewAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        System.out.println("📒 Contact List:");
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    // Find a contact by ID
    public Contact findContactById(String id) {
        for (Contact c : contacts) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null; // not found
    }

    // Find contacts by name (can return multiple)
    public List<Contact> findContactsByName(String name) {
        return contacts.stream()
                .filter(c -> c.getFullName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Update contact by ID
    public boolean updateContact(String id, Contact newData) {
        Contact existing = findContactById(id);
        if (existing != null) {
            existing.setFirstName(newData.getFirstName());
            existing.setLastName(newData.getLastName());
            existing.setEmail(newData.getEmail());
            existing.setPhone(newData.getPhone());
            existing.setAddress(newData.getAddress());
            existing.setCompany(newData.getCompany());
            existing.setNotes(newData.getNotes());
            System.out.println("✏️ Contact updated: " + existing.getFullName());
            return true;
        }
        return false;
    }

    // Delete contact by ID
    public boolean deleteContact(String id) {
        Contact existing = findContactById(id);
        if (existing != null) {
            contacts.remove(existing);
            System.out.println("🗑️ Contact deleted: " + existing.getFullName());
            return true;
        }
        return false;
    }
}
