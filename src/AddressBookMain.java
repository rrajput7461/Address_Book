import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AddressBookSystem system = new AddressBookSystem();

        while (true) {
            System.out.println("\n--- Address Book System ---");
            System.out.println("1. Add Address Book");
            System.out.println("2. Add Contact to Address Book");
            System.out.println("3. Display Address Books");
            System.out.println("4. Display Contacts of Address Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Address Book Name: ");
                    String bookName = sc.nextLine();

                    if (system.addAddressBook(bookName)) {
                        System.out.println("Address Book Created Successfully");
                    } else {
                        System.out.println("Address Book already exists");
                    }
                    break;

                case 2:
                    System.out.print("Enter Address Book Name: ");
                    String name = sc.nextLine();
                    AddressBook book = system.getAddressBook(name);

                    if (book == null) {
                        System.out.println("Address Book not found");
                        break;
                    }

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
                    sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Contact contact = new Contact(
                            fname, lname, address,
                            city, state, zip,
                            phone, email
                    );

                    book.addContact(contact);
                    break;

                case 3:
                    system.displayAddressBooks();
                    break;

                case 4:
                    System.out.print("Enter Address Book Name: ");
                    String bookToView = sc.nextLine();
                    AddressBook viewBook = system.getAddressBook(bookToView);

                    if (viewBook == null) {
                        System.out.println("Address Book not found");
                    } else {
                        viewBook.displayContacts();
                    }
                    break;

                case 5:
                    System.out.println("Exiting Address Book System");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
