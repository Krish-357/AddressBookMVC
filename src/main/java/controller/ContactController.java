package controller;

import java.util.List;
import java.util.Scanner;
import model.Contact;
import model.ContactModel;
import view.ContactView;

public class ContactController {
    private ContactModel model;
    private ContactView view;
    private Scanner scanner;

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
        scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            view.displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    deleteContact();
                    break;
                case 3:
                    updateContact();
                    break;
                case 4:
                    searchContact();
                    break;
                case 5:
                    view.displayContacts(model.getAllContacts());
                    break;
                case 6:
                    model.sortContactsByName();
                    view.displayMessage("Contacts sorted by Name.");
                    break;
                case 7:
                    model.sortContactsByPhoneNumber();
                    view.displayMessage("Contacts sorted by Phone Number.");
                    break;
                case 8:
                    model.sortContactsByEmail();
                    view.displayMessage("Contacts sorted by Email.");
                    break;
                case 9:
                    view.displayMessage("Exiting Address Book. Goodbye!");
                    break;
                default:
                    view.displayMessage("Invalid choice. Try again.");
            }

        } while (choice != 9);
    }

    private void addContact() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        model.addContact(new Contact(name, phone, email, address));
        view.displayMessage("Contact added successfully.");
    }

    private void deleteContact() {
        System.out.print("Enter Name of contact to delete: ");
        String name = scanner.nextLine();
        model.deleteContact(name);
        view.displayMessage("Contact deleted if existed.");
    }

    private void updateContact() {
        System.out.print("Enter Name of contact to update: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter New Phone Number: ");
        String newPhone = scanner.nextLine();
        System.out.print("Enter New Email: ");
        String newEmail = scanner.nextLine();
        System.out.print("Enter New Address: ");
        String newAddress = scanner.nextLine();

        model.updateContact(name, new Contact(newName, newPhone, newEmail, newAddress));
        view.displayMessage("Contact updated successfully.");
    }

    private void searchContact() {
        System.out.print("Enter Name, Phone Number, or Email to search: ");
        String keyword = scanner.nextLine();
        List<Contact> results = model.searchContact(keyword);
        view.displayContacts(results);
    }
}
