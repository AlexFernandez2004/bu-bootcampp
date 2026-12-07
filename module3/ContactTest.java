import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest {

    private Contact contact;

    // Runs before every test, so each test starts with a fresh Contact
    @BeforeEach
    void setUp() {
        contact = new Contact("Alice", "555-1234");
    }

    @Test
    void constructor_validArguments_createsContact() {
        assertNotNull(contact);
    }

    @Test
    void getName_afterConstruction_returnsName() {
        assertEquals("Alice", contact.getName());
    }

    @Test
    void getPhone_afterConstruction_returnsPhone() {
        assertEquals("555-1234", contact.getPhone());
    }

    @Test
    void toString_validContact_returnsNameAndPhoneSeparatedByPipe() {
        assertEquals("Alice | 555-1234", contact.toString());
    }

    @Test
    void constructor_emptyStrings_storesEmptyValues() {
        Contact empty = new Contact("", "");

        assertEquals("", empty.getName());
        assertEquals("", empty.getPhone());
    }
}
