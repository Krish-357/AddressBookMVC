package view;

import java.util.List;
import model.Contact;

public class ContactView {

    public void displayMenu() {
        System.out.println("\n=== Address Book Menu ===");
        System.out.println("1. Add Contact");
        System.out.println("2. Delete Contact");
        System.out.println("3. Update Contact");
        System.out.println("4. Search Contact");
        System.out.println("5. Display All Contacts");
        System.out.println("6. Sort Contacts by Name");
        System.out.println("7. Sort Contacts by Phone Number");
        System.out.println("8. Sort Contacts by Email");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }

    public void displayContacts(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
