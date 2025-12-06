package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;

public class EventTest {

    Event event;
    LocalDateTime date = LocalDateTime.of(2025,12,10,19,00);
    Address testAddressEvent = new Address("Papagou",16,"Athina","15261");
    Store testStore = new Store(testAddressEvent,"10:00 - 24:00");
    Address testAddressCustomer = new Address("Perikleous",40,"Athina","15263");

    Customer testCustomer = new Customer("Nikos12","0000","nikos12@aueb.gr","Nikos Nikolaou",testAddressCustomer);


    @Before
    public void setUp() throws Exception {
        event = new Event("FIFA TOURNAMENT","Participant's age should be over 14, participation = 5 euros"
        ,"2V2 Tournament",date,"19:00",testStore);

        event.addCustomer(testCustomer);


    }

    @Test
    public void checkCustomerList(){
        assertEquals(1,event.getCustomerList().size());
        assertTrue(event.getCustomerList().contains(testCustomer));
    }

    @Test
    public void checkFields(){
        assertEquals("FIFA TOURNAMENT", event.getTitle());
        assertEquals("Participant's age should be over 14, participation = 5 euros", event.getRequirements());
        assertEquals("2V2 Tournament", event.getDescription());
        assertEquals("19:00", event.getHour());
        assertEquals(date, event.getDate());
        assertEquals(testStore, event.getStore());
    }
}