package gr.softeng.team14.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Store {

    private String operating_hours;
    private Address address;

    private List<Event> eventList = new ArrayList<>();
    private List<PC> PCList = new ArrayList<>();
    private List<Reservation> reservationList = new ArrayList<>();
    private List<Reservation> reservationActiveList = new ArrayList<>();

    private List<Employee> employeeList = new ArrayList<>();

    public List<Reservation> getReservationActiveList() {
        return reservationActiveList;
    }

    public void setReservationActiveList(List<Reservation> reservationActiveList) {
        this.reservationActiveList = reservationActiveList;
    }

    public int getAvailable_pcs() {
        int sum = 0;

        for (int i = 0; i < PCList.size(); i++){
            PC pc = PCList.get(i);
            if (pc.isAvailable()){
                sum++;
            }
        }

        return sum;
    }


    public List<Event> getEventList() {
        return eventList;
    }

    public void setEventList(List<Event> eventList) {
        this.eventList = eventList;
    }

    public List<PC> getPCList() {
        return PCList;
    }

    public void setPCList(List<PC> PCList) {
        this.PCList = PCList;
    }

    public List<Reservation> getReservationList() {
        return reservationList;
    }

    public void setReservationList(List<Reservation> reservationList) {
        this.reservationList = reservationList;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public Store(Address address, String operating_hours){
        this.address = address;
        this.operating_hours = operating_hours;
    }

    public String getOperating_hours() {
        return operating_hours;
    }

    public void setOperating_hours(String operating_hours) {
        this.operating_hours = operating_hours;
    }


    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }


    public void setAvailablePCs(){

        LocalDateTime now = LocalDateTime.now();

        for (int i = 0; i < reservationActiveList.size(); i++){

            Reservation res = reservationActiveList.get(i);

            LocalDateTime startTime = res.getDate();
            LocalDateTime endTime = startTime.plusHours(res.getDuration());

            if (now.isAfter(endTime) || now.isBefore(startTime)) {


                res.getPc().setAvailable(true);


                reservationActiveList.remove(res);

                i--;
            }
        }
    }





}
