package gr.softeng.team14.domain;

import java.time.LocalDateTime;

public class Reservation {
    private LocalDateTime date;
    private String hour;
    private int duration;

    //private double total_price;

    private PC pc;

    public PC getPc() {
        return pc;
    }

    public void setPc(PC pc) {
        this.pc = pc;
    }

    Reservation(LocalDateTime date, String hour, int duration, PC pc){
        this.date = date;
        this.hour = hour;
        this.duration = duration;
        this.pc = pc;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getHour() {
        return hour;
    }

    public void setHour(String hour) {
        this.hour = hour;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    private double getTotalPrice() {
        double rawPrice = 1.25 * duration;
        return Math.round(rawPrice * 100.0) / 100.0;
        //round to 2 decimals
    }
}
