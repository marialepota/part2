
package com.mycompany.validatepassword;

public class Validatepassword {

    public static void main(String[] args) {
        import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuickChatAppTest {

    // USERNAME TESTS
    @Test
    void validUsername() {
        assertTrue(QuickChatApp.validateUsername("ab_c"));
    }

    @Test
    void invalidUsernameNoUnderscore() {
        assertFalse(QuickChatApp.validateUsername("abcde"));
    }

    // PASSWORD TESTS
    @Test
    void validPassword() {
        assertTrue(QuickChatApp.validatePassword("Abcdef1!"));
    }

    @Test
    void invalidPasswordNoUpper() {
        assertFalse(QuickChatApp.validatePassword("abcdef1!"));
    }

    @Test
    void invalidPasswordNoNumber() {
        assertFalse(QuickChatApp.validatePassword("Abcdefg!"));
    }

    // RECIPIENT TESTS
    @Test
    void validRecipient() {
        assertTrue(Message.checkRecipient("+2783"));
    }

    @Test
    void invalidRecipient() {
        assertFalse(Message.checkRecipient("2783123456"));
    }

    // MESSAGE OBJECT TESTS
    @Test
    void messageIdLength() {
        Message m = new Message(1, "+2783", "Hi");
        assertEquals(10, m.getMessageId().length());
    }

    @Test
    void messageNumberCorrect() {
        Message m = new Message(3, "+2783", "Hi");
        assertEquals(3, m.getMessageNumber());
    }

    @Test
    void messageHashExists() {
        Message m = new Message(1, "+2783", "Hi");
        assertNotNull(m.getMessageHash());
    }
}