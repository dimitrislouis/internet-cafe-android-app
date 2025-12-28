package gr.softeng.team14.domain;

import java.util.Objects;

public class Address {
    private String street;
    private int number;
    private String city;
    private String zip_code;

    public Address(String street, int number, String city, String zip_code){
        this.street = street;
        this.number = number;
        this.city = city;
        this.zip_code = zip_code;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getZip_code() {
        return zip_code;
    }

    public void setZip_code(String zip_code) {
        this.zip_code = zip_code;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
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
