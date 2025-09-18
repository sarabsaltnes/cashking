package cashking.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserAccountTest {

    @Test
    void testDeposit() {
        //Creating a UserAccount
        UserAccount ua1 = new UserAccount(500.0);

        //Checking that an exception is thrown when trying to depoisit a negative amount of money
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ua1.deposit(-100.0);;
        }, "Attempting to deposit a negative amount. Should throw an exception");
        
        //Depositing 500
        ua1.deposit(500.0);

        //Checking that the balance of the account has increased with the amount deposited
        Assertions.assertEquals(1000.0, ua1.getBalance());
    }

    @Test
    void testWithdraw() {
        //Creating a UserAccount
        UserAccount ua2 = new UserAccount(500.0);

        //Checking that an exception is thrown when trying to withdraw a negative amount of money
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ua2.withdraw(-100.0);;
        }, "Attempting to withdraw a negative amount. Should throw an exception");

        //Checking that an exception is thrown when trying to withdraw more money than the account contains
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ua2.withdraw(600.0);
        }, "Attempting to withdraw more money than the account balance. Should throw an exception");

        //Withdrawing a legal amount of money
        ua2.withdraw(100.0);

        //Checking that the balance of the account has decreased with the amount withdrawn
        Assertions.assertEquals(400.0, ua2.getBalance());
    }
}
