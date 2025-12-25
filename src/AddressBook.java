import java.util.ArrayList;

public class AddressBook {

    private ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact Added Successfully");
    }

    public boolean editContact(String firstName,
                               String newCity,
                               String newState,
                               long newPhone,
                               String newEmail) {

        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                c.setCity(newCity);
                c.setState(newState);
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                return true;
            }
        }
        return false;
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }

        for (Contact c : contacts) {
            System.out.println(c);
        }
    }
    public boolean deleteContact(String firstName) {

        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                contacts.remove(c);
                return true;
            }
        }
        return false;
    }
}
