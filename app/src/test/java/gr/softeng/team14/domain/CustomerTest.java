package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;


public class CustomerTest {

    private Customer customer;
    private Address address;

    @Before
    public void setUp() {
        address = new Address("Patission", 10, "Athens", "11144");
        customer = new Customer(
                "john_z",
                "password123",
                "johnz@gmail.com",
                "John Zorbas",
                address
        );
    }

    @Test
    public void testAddress() {
        assertEquals(address, customer.getAddress());
        assertEquals("Patission", customer.getAddress().getStreet());
    }

    @Test
    public void testDigitalWallet() {
        assertEquals(0.0, customer.getDigitalWallet().getBalance(), 0.001);

        customer.getDigitalWallet().deposit(50.0);
        assertEquals(50.0, customer.getDigitalWallet().getBalance(), 0.001);

        customer.getDigitalWallet().withdraw(20.0);
        assertEquals(30.0, customer.getDigitalWallet().getBalance(), 0.001);
    }

    @Test
    public void testListsInitiallyEmpty() {
        assertTrue(customer.getReservationList().isEmpty());
        assertTrue(customer.getEventList().isEmpty());
    }
}
