import java.util.Scanner;
public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AddressBook book = new AddressBook();
        System.out.println("Enter Contact Details");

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

        // Delete contact
        System.out.print("\nEnter First Name to Delete: ");
        String deleteName = sc.nextLine();

        boolean deleted = book.deleteContact(deleteName);

        if (deleted) {
            System.out.println("Contact Deleted Successfully");
        } else {
            System.out.println("Contact Not Found");
        }

        System.out.println("\nFinal Address Book:");
        book.displayContacts();
    }
}
