import java.util.ArrayList;
public class AddressBook {
    private ArrayList<Contact> contacts = new ArrayList<>();
    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact Added Successfully");
    }
    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }
        System.out.println("\nAddress Book Contacts:");
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }
}
