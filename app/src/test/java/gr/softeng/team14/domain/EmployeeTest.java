package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class EmployeeTest {

    private Employee employee;
    private Store store;

    @Before
    public void setUp() {
        store = new Store(new Address("Kaftatzoglou", 20, "Athens", "11144"), "09:00-21:00");

        employee = new Employee(
                "GiorgosT",
                "password",
                "giorgost@gmail.com",
                "Giorgos Tentoglou",
                store
        );
    }

    @Test
    public void testUsername() {
        assertEquals("GiorgosT", employee.getUsername());
        employee.setUsername("GiorgosK");
        assertEquals("GiorgosK", employee.getUsername());
    }

    @Test
    public void testEmail() {
        assertEquals("giorgost@gmail.com", employee.getEmail());
        employee.setEmail("giorgosk@gmail.com");
        assertEquals("giorgosk@gmail.com", employee.getEmail());
    }

    @Test
    public void testFullName() {
        assertEquals("Giorgos Tentoglou", employee.getFull_name());
        employee.setFull_name("Giorgos Kostoulas");
        assertEquals("Giorgos Kostoulas", employee.getFull_name());
    }

    @Test
    public void testStore() {
        assertEquals(store, employee.getStore());

        Store newStore = new Store(new Address("Panepistimiou", 5, "Athens", "10679"), "10:00-22:00");
        employee.setStore(newStore);
        assertEquals(newStore, employee.getStore());
    }
}
