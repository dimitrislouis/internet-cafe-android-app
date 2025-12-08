package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class StoreTest {

    private Store store;
    private PC pc1;
    private PC pc2;

    @Before
    public void setUp() throws Exception {
        Address address = new Address("Stadiou", 20, "Athens", "10101");
        store = new Store(address, "08:00-20:00");


        pc1 = new PC(store, 1);
        pc2 = new PC(store, 2);


        List<PC> pcs = new ArrayList<>();
        pcs.add(pc1);
        pcs.add(pc2);
        store.setPCList(pcs);
    }


    @Test
    public void shouldCountAvailablePCs() {

        assertEquals(2, store.getAvailable_pcs());


        pc1.setAvailable(false);
        assertEquals(1, store.getAvailable_pcs());


        pc2.setAvailable(false);
        assertEquals(0, store.getAvailable_pcs());
    }


    @Test
    public void shouldFreeUpPcWhenReservationExpired() {

        pc1.setAvailable(false);


        Reservation expiredRes = new Reservation(LocalDateTime.now().minusHours(5), 2, pc1);


        store.getReservationActiveList().add(expiredRes);


        store.setAvailablePCs();


        assertTrue("PC should become available after reservation expiry", pc1.isAvailable());
        assertTrue( "Expired reservation should be removed", store.getReservationActiveList().isEmpty());
    }

    @Test
    public void shouldKeepPcUnavailableIfReservationIsActive() {

        pc1.setAvailable(false);


        Reservation activeRes = new Reservation(LocalDateTime.now().minusMinutes(10), 2, pc1);

        store.getReservationActiveList().add(activeRes);

        store.setAvailablePCs();

        assertFalse(pc1.isAvailable());
        assertEquals(1, store.getReservationActiveList().size());
    }
}