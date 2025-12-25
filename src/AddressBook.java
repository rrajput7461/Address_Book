public class AddressBook {
    Contact contact;
    public void addContact(Contact contact) {
        this.contact = contact;
        System.out.println("Contact Added: " + contact);
    }
}
