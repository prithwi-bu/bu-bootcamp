import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Alice", "555-1234");
    }

    @Test
    void testConstructorSetsName() {
        assertEquals("Alice", contact.getName());
    }

    @Test
    void testConstructorSetsPhone() {
        assertEquals("555-1234", contact.getPhone());
    }

    @Test
    void testGetName() {
        assertEquals("Alice", contact.getName());
    }

    @Test
    void testGetPhone() {
        assertEquals("555-1234", contact.getPhone());
    }

    @Test
    void testToString() {
        assertEquals("Alice | 555-1234", contact.toString());
    }

    // Additional Test #1
    @Test
    void testDifferentContactValues() {
        Contact c = new Contact("Bob", "999-8888");

        assertEquals("Bob", c.getName());
        assertEquals("999-8888", c.getPhone());
    }

    // Additional Test #2
    @Test
    void testTwoContactsAreIndependent() {
        Contact c1 = new Contact("John", "111-1111");
        Contact c2 = new Contact("John", "222-2222");

        assertEquals("111-1111", c1.getPhone());
        assertEquals("222-2222", c2.getPhone());
    }
}