import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact ada;

    // Runs before every test, so each test starts with a fresh Contact
    @BeforeEach
    void setUp() {
        ada = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_setsNameCorrectly() {
        assertEquals("Ada Lovelace", ada.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals("+1 617 555 0101", ada.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        Contact c = new Contact("Grace Hopper", "555-0000");
        assertEquals("Grace Hopper", c.getName());
    }

    @Test
    void toString_containsName() {
        Contact c = new Contact("Alan Turing", "555-0001");
        assertTrue(c.toString().contains("Alan Turing"));
    }

    @Test
    void toString_containsPhone() {
        Contact c = new Contact("Alan Turing", "555-0001");
        assertTrue(c.toString().contains("555-0001"));
    }

    // Additional test (not from the module examples)

    @Test
    void twoContacts_withSameName_areIndependent() {
        Contact other = new Contact("Ada Lovelace", "555-9999");
        assertNotSame(ada, other);
        assertEquals("+1 617 555 0101", ada.getPhone());
        assertEquals("555-9999", other.getPhone());
    }
}
