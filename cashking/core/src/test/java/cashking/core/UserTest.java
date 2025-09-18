package cashking.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserTest {

    private User user;
    private UserAccount userAccount;

    @BeforeEach
    void setUp() {
        this.userAccount = new UserAccount(0.0);
        this.user = new User("19345678901", "pass123", userAccount);
    }

    @Test
    void testCheckPassword() {
        //Tests if correct password is valid
        Assertions.assertTrue(user.checkPassword("pass123"), "Password with 5+ characters and a number should be valid");

        //Tests if a password with less than 5 characters is invalid
        Assertions.assertFalse(user.checkPassword("abcd"), "Password without a number or less than 5 characters should be invalid");

        //Tests if a password without any numbers is invalid
        Assertions.assertFalse(user.checkPassword("abcdef"), "Password without any numbers should be invalid");
    }

    @Test
    void testCheckUsername() {
        //Test that correct username is valid
        Assertions.assertTrue(user.checkUsername("12345678901"), "Username with exactly 11 numeric characters should be valid");

        //Test that username with fewer than 11 characters should be invalis
        Assertions.assertFalse(user.checkUsername("12345"), "Username with fewer than 11 characters should be invalid");

        //Test that username with more than 11 characters should be invalis
        Assertions.assertFalse(user.checkUsername("123456789012"), "Username with more than 11 characters should be invalid");

        //Test that username with non-numeric characters should be invalid
        Assertions.assertFalse(user.checkUsername("12345abc901"), "Username with non-numeric characters should be invalid");
    }
}
