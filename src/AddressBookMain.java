import java.util.Scanner;
public class AddressBookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Name: ");
        String fname = sc.nextLine();
        System.out.print("Enter Last Name: ");
        String lname = sc.nextLine();
        AddressBook book = new AddressBook();
        Contact c = new Contact(fname, lname,
                "Address", "City", "State", 123456, 9876543210L, "email@test.com");
        book.addContact(c);
    }
}
