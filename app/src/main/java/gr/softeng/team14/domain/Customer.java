package gr.softeng.team14.domain;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User{
    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    private Address address;
    public Customer(String username, String password, String email, String full_name, Address address) {
        super(username, password, email, full_name);
        this.address = address;
    }


    private List<Reservation> reservationList = new ArrayList<>();
    private List<Event> eventList = new ArrayList<>();

    public List<Event> getEventList() {
        return eventList;
    }

    public void setEventList(List<Event> eventList) {
        this.eventList = eventList;
    }

    public List<Reservation> getReservationList() {
        return reservationList;
    }

    public void setReservationList(List<Reservation> reservationList) {
        this.reservationList = reservationList;
    }

    private DigitalWallet digitalWallet = new DigitalWallet();

    public DigitalWallet getDigitalWallet() {
        return digitalWallet;
    }

    public void setDigitalWallet(DigitalWallet digitalWallet) {
        this.digitalWallet = digitalWallet;
    }
}
