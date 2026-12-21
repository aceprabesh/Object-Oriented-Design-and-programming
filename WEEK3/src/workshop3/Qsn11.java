package workshop3;

// Address class
class Address {

    // Private attributes
    private String street;
    private String city;
    private String zipCode;

    // Setter methods
    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    // Getter methods
    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getZipCode() {
        return zipCode;
    }
}

public class Qsn11 {

    public Qsn11() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create an Address object
        Address address = new Address();

        // Set values using setter methods
        address.setStreet("Main Road");
        address.setCity("Biratnagar");
        address.setZipCode("56613");

        // Display values using getter methods
        System.out.println("Street: " + address.getStreet());
        System.out.println("City: " + address.getCity());
        System.out.println("Zip Code: " + address.getZipCode());
    }
}