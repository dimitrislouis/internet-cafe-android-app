package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;

public class ReservationTest {

    private PC pc;

    @Before
    public void setUp() throws Exception {
        Address address = new Address("Panepistimiou", 5, "Athens", "10000");
        Store store = new Store(address, "10:00-22:00");
        pc = new PC(store, 101);
    }


    @Test
    public void shouldCalculateTotalPrice() {

        Reservation res = new Reservation(LocalDateTime.now(), 4, pc);

        //price per hour = 1.25
        assertEquals(5.00, res.getTotalPrice(), 0.01);
    }

    @Test
    public void shouldInitializeCorrectly() {
        LocalDateTime now = LocalDateTime.now();
        Reservation res = new Reservation(now, 2, pc);

        assertEquals(now, res.getDate());
        assertEquals(2, res.getDuration());
        assertEquals(pc, res.getPc());
    }
}