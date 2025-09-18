package cashking.accsessdata;

import java.io.IOException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import cashking.core.Bank;
import cashking.persistance.UsersOverview;

@TestInstance(Lifecycle.PER_CLASS)
public class CashkingLocalAccessTest {

    private CashkingLocalAccess cashkingLocalAccess;
    private Bank savedBank;
    UsersOverview usersOverview = new UsersOverview("default");

    @BeforeAll
    public void setUp(){
        cashkingLocalAccess = new CashkingLocalAccess("default");
        savedBank = cashkingLocalAccess.getBank();
        Assertions.assertNotNull(savedBank);
    }

    @Test
    public void testGetBank(){
        Assertions.assertNotNull(cashkingLocalAccess.getBank());
    }

    @Test
    public void testWithValidLogin(){
        cashkingLocalAccess.newUser("12345678911", "password123");
        cashkingLocalAccess.logInUser("12345678911", "password123");

        Assertions.assertEquals(0.0, cashkingLocalAccess.getBalance());
        
        Assertions.assertDoesNotThrow( () -> cashkingLocalAccess.deposit(50.0));
        Assertions.assertEquals(50.0, cashkingLocalAccess.getBalance());

        Assertions.assertDoesNotThrow(() -> cashkingLocalAccess.withdraw(25.0));
        Assertions.assertEquals(25.0, cashkingLocalAccess.getBalance());

        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.withdraw(30.0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.deposit(-2.0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.withdraw(30.0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.deposit(-2.0));

    }

    @Test
    public void testInvalidArguments(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.logInUser("123", "password1"));
        cashkingLocalAccess.newUser("12345678920", "password123");
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.newUser("12345678920", "password123"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingLocalAccess.newUser("12345678920", "password"));
    }

    @Test
    public void testUpdateBank() {
        Assertions.assertDoesNotThrow(() -> cashkingLocalAccess.updateBank());
    }

    @Test
    public void testReinitialize(){
        Bank cleanBank = new Bank();
        try{
        usersOverview.cleanSaveUsers(cleanBank);
        cashkingLocalAccess.reInitialize();
        Assertions.assertEquals(cleanBank.getUsers(), cashkingLocalAccess.getBank().getUsers());
        } catch (IOException e){
            e.printStackTrace();
        }
    }


    @AfterEach
    public void reset(){
        try{
        usersOverview.cleanSaveUsers(savedBank);
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
