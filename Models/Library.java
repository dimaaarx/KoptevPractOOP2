package Models;

public class Library {

    private String name;
    private String address;

    public Library(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void addBook() {
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "', address='" + address + "'}";
    }
}
