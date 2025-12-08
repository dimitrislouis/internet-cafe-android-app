package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class PCTest {

    private PC pc;
    private Store store;

    @Before
    public void setUp() throws Exception {
        Address address = new Address("Patision", 13, "Athens", "10563");
        store = new Store(address, "09:00-21:00");

        pc = new PC(store, 1);
    }


    @Test
    public void shouldInitializeCorrectly() {
        assertEquals(1, pc.getID());
        assertEquals(store, pc.getStore());
        assertTrue("PC should be available by default" ,pc.isAvailable());
    }

    @Test
    public void shouldToggleAvailability() {
        pc.setAvailable(false);
        assertFalse(pc.isAvailable());

        pc.setAvailable(true);
        assertTrue(pc.isAvailable());
    }

}