package gr.softeng.team14.domain;

import java.util.Objects;

public class Address {
    private String street;
    private int number;
    private String city;
    private String zip_code;

    Address(String street, int number, String city, String zip_code){
        this.street = street;
        this.number = number;
        this.city = city;
        this.zip_code = zip_code;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return number == address.number && Objects.equals(street, address.street) && Objects.equals(city, address.city) && Objects.equals(zip_code, address.zip_code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, number, city, zip_code);
    }
}
