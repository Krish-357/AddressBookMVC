package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ContactModel {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void deleteContact(String name) {
        contacts.removeIf(contact -> contact.getName().equalsIgnoreCase(name));
    }

    public void updateContact(String name, Contact newContact) {
        deleteContact(name);
        addContact(newContact);
    }

    public List<Contact> searchContact(String keyword) {
        List<Contact> result = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(keyword) || 
                contact.getPhoneNumber().equalsIgnoreCase(keyword) || 
                contact.getEmail().equalsIgnoreCase(keyword)) {
                result.add(contact);
            }
        }
        return result;
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public void sortContactsByName() {
        contacts.sort(Comparator.comparing(Contact::getName));
    }

    public void sortContactsByPhoneNumber() {
        contacts.sort(Comparator.comparing(Contact::getPhoneNumber));
    }

    public void sortContactsByEmail() {
        contacts.sort(Comparator.comparing(Contact::getEmail));
    }
}
