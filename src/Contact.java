public class Contact {
    private final String firstName;
    private final String lastName;
    private final String city;
    private final long phone;
    public Contact(String firstName, String lastName, String address,
                   String city, String state, int zip,
                   long phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.phone = phone;
    }

    public String toString() {
        return firstName + " " + lastName + ", " + city + ", " + phone;
    }
}