
package com.mycompany.usernamevalidation;
import org.junit.jupiter.api.Test;

public class usernamevalidation {

    @Test
    void testValidUsername() {
        assertTrue(usernamevalidation.validateUsername("ab_c"));
    }

    @Test
    void testInvalidUsername_NoUnderscore() {
        assertFalse(usernamevalidation.validateUsername("abcde"));
    }

    @Test
    void testInvalidUsername_TooLong() {
        assertFalse(usernamevalidation.validateUsername("abc_def"));
    }
}
