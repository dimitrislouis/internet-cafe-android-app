package gr.softeng.team14.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class UserTest {

    private User user;

    @Before
    public void setUp() {
        user = new User("giannis10", "password", "giannis10@gmail.com", "Giannis Zorbas");
    }

    @Test
    public void testUsername() {
        assertEquals("giannis10", user.getUsername());
        user.setUsername("giannis7");
        assertEquals("giannis7", user.getUsername());
    }

    @Test
    public void testPassword() {
        assertEquals("password", user.getPassword());
        user.setPassword("newpass");
        assertEquals("newpass", user.getPassword());
    }

    @Test
    public void testEmail() {
        assertEquals("giannis10@gmail.com", user.getEmail());
        user.setEmail("giannis7@gmail.com");
        assertEquals("giannis7@gmail.com", user.getEmail());
    }

    @Test
    public void testFullName() {
        assertEquals("Giannis Zorbas", user.getFull_name());
        user.setFull_name("Giannis Zervas");
        assertEquals("Giannis Zervas", user.getFull_name());
    }
}

