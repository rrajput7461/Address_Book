public class Contact {

    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private int zip;
    private long phone;
    private String email;
    public Contact(String firstName, String lastName, String address,
                   String city, String state, int zip,
                   long phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setState(String state) {
        this.state = state;
    }
    public void setPhone(long phone) {
        this.phone = phone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String toString() {
        return firstName + " " + lastName + ", " +
                address + ", " + city + ", " +
                state + ", " + zip + ", " +
                phone + ", " + email;
    }
}
