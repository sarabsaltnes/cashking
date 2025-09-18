package cashking.core;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankTest {

    private Bank bank;
    private User user1;
    private User user2;


    /**
     * Before each test: Creating a bank and registering a user at the bank.
     */
    @BeforeEach
    void setup() {
        this.bank = new Bank();
        this.user1 = new User("12345678901", "pass123", new UserAccount(0.0));
        this.user2 = new User("10987654321", "password1", new UserAccount(100.0));
        bank.addUser(user1);
    }

    @Test
    void testAddUser() {
        //Checking that an exception is thrown when trying to register an account that already is registered
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            this.bank.addUser(user1);
        }, "Trying to add an account that is already registered in the bank. Should throw an exception");

        //Adding the UserAccount to the bank
        this.bank.addUser(user2);

        //Checking that the bank has two registered accounts
        Assertions.assertEquals(2, bank.getUsers().size());
    }

    @Test
    void testRemoveAccount() {
        //Creating a new User. Note: The account is not registered at the bank.
        User user3 = new User("13345678961", "pass111", new UserAccount(0.0));

        //Checking that an exception is thrown when trying to remove an account that is not registered at the bank.
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.removeUser(user3);
        }, "Trying to remove an account that is not registered. Should throw an exception.");

        //Removing an account from the bank
        bank.removeUser(user1);
        
        //Checking that the bank has zero registered accounts
        Assertions.assertEquals(0, bank.getUsers().size());
    }

    @Test
    void testContainsAccount() {

        // Bank should contain user1 but not user2
        Assertions.assertTrue(bank.containsUser(user1), "Bank should contain user1");
        Assertions.assertFalse(bank.containsUser(user2), "Bank should not contain user2 since it's not added yet");
    }

    @Test
    void testGetUsers() {
        // Bank should initially contain only one user
        List<User> users = bank.getUsers();
        Assertions.assertEquals(1, users.size(), "Bank should contain exactly one user");
        Assertions.assertEquals(user1, users.get(0), "The user in the bank should be user1");

        // Attempt to retrieve user1 with incorrect credentials should throw an exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.getUser("12345678901", "wrongpass");
        }, "Incorrect password should throw an exception");

        // Attempt to retrieve a user that does not exist should also throw an exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.getUser("00000000000", "password");
        }, "Non-existent user ID should throw an exception");
    }
}
