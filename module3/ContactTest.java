import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class ContactTest {

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }


    @Test
    void constructor_setsNameCorrectly() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void toString_containsName() {
        assertTrue(contact.toString().contains("Ada Lovelace"));
    }

    @Test
    void toString_containsPhone() {
        assertTrue(contact.toString().contains("+1 617 555 0101"));
    }

    @Test
    void contactsWithSameNameAreIndependent() {
    Contact firstContact = new Contact("Ada Lovelace", "111-111-1111");
    Contact secondContact = new Contact("Ada Lovelace", "222-222-2222");

    assertNotSame(firstContact, secondContact);
    assertEquals("Ada Lovelace", firstContact.getName());
    assertEquals("Ada Lovelace", secondContact.getName());

    assertEquals("111-111-1111", firstContact.getPhone());
    assertEquals("222-222-2222", secondContact.getPhone());
}

}
