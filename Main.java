import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact by Name");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    // Add contact
                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter Company: ");
                    String company = scanner.nextLine();
                    System.out.print("Enter Notes: ");
                    String notes = scanner.nextLine();

                    Contact newContact = new Contact(firstName, lastName, email, phone, address, company, notes);
                    manager.addContact(newContact);
                    break;

                case 2:
                    // View contacts
                    manager.viewAllContacts();
                    break;

                case 3:
                    // Update contact
                    System.out.print("Enter Contact ID to update: ");
                    String updateId = scanner.nextLine();
                    Contact oldContact = manager.findContactById(updateId);
                    if (oldContact == null) {
                        System.out.println("❌ Contact not found.");
                    } else {
                        System.out.print("Enter New First Name: ");
                        String uFirstName = scanner.nextLine();
                        System.out.print("Enter New Last Name: ");
                        String uLastName = scanner.nextLine();
                        System.out.print("Enter New Email: ");
                        String uEmail = scanner.nextLine();
                        System.out.print("Enter New Phone: ");
                        String uPhone = scanner.nextLine();
                        System.out.print("Enter New Address: ");
                        String uAddress = scanner.nextLine();
                        System.out.print("Enter New Company: ");
                        String uCompany = scanner.nextLine();
                        System.out.print("Enter New Notes: ");
                        String uNotes = scanner.nextLine();

                        Contact updatedContact = new Contact(updateId, uFirstName, uLastName, uEmail, uPhone, uAddress, uCompany, uNotes);
                        manager.updateContact(updateId, updatedContact);
                    }
                    break;

                case 4:
                    // Delete contact
                    System.out.print("Enter Contact ID to delete: ");
                    String deleteId = scanner.nextLine();
                    if (!manager.deleteContact(deleteId)) {
                        System.out.println("❌ Contact not found.");
                    }
                    break;

                case 5:
                    // Search by name
                    System.out.print("Enter name to search: ");
                    String searchName = scanner.nextLine();
                    List<Contact> results = manager.findContactsByName(searchName);
                    if (results.isEmpty()) {
                        System.out.println("❌ No contacts found.");
                    } else {
                        System.out.println("🔍 Search Results:");
                        for (Contact c : results) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 6:
                    // Exit
                    System.out.println("👋 Exiting Contact Management System. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
}
