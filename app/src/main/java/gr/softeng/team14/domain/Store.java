package gr.softeng.team14.domain;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private String operating_hours;
    private int available_pcs;
    private Address address;

    private List<Event> eventList = new ArrayList<>();
    private List<PC> PCList = new ArrayList<>();
    private List<Reservation> reservationList= new ArrayList<>();





    Store(Address address, String operating_hours){
        this.address = address;
        this.operating_hours = operating_hours;
    }

    public String getOperating_hours() {
        return operating_hours;
    }

    public void setOperating_hours(String operating_hours) {
        this.operating_hours = operating_hours;
    }

//    public int getAvailable_pcs() {
//        return available_pcs;
//    }
//
//    public void setAvailable_pcs(int available_pcs) {
//        this.available_pcs = available_pcs;
//    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }



}
