package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class EmailValidatorTest {

//    public class EmailValidator {
//     public static boolean isValid(String email) {
//         return email.startsWith("@") && email.endsWith(".com");
//   }
// Eine gültige Adresse: user@example.com

// Eine ungültige Adresse: userexample.org

    @Test
    public void EmailValidatorIsTrue() {
        assertTrue(EmailValidator.isValid("user@example.com"));
    }


    @Test

    public void EmailValidatorIsFalse() {
        assertFalse(EmailValidator.isValid(" userexample.org"));
    }
}
