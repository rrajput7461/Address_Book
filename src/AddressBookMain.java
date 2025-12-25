import java.util.Scanner;
public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook book = new AddressBook();
        char choice;
        do {
            System.out.println("\nEnter Contact Details");

            System.out.print("First Name: ");
            String fname = sc.nextLine();

            System.out.print("Last Name: ");
            String lname = sc.nextLine();

            System.out.print("Address: ");
            String address = sc.nextLine();

            System.out.print("City: ");
            String city = sc.nextLine();

            System.out.print("State: ");
            String state = sc.nextLine();

            System.out.print("Zip: ");
            int zip = sc.nextInt();

            System.out.print("Phone: ");
            long phone = sc.nextLong();
            sc.nextLine(); // clear buffer

            System.out.print("Email: ");
            String email = sc.nextLine();

            Contact contact = new Contact(
                    fname, lname, address,
                    city, state, zip,
                    phone, email
            );

            book.addContact(contact);

            System.out.print("\nDo you want to add another contact? (y/n): ");
            choice = sc.next().charAt(0);
            sc.nextLine(); // clear buffer

        } while (choice == 'y' || choice == 'Y');

        // Display all contacts
        book.displayContacts();

        sc.close();
    }
}
