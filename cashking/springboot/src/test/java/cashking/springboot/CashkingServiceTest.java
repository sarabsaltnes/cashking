package cashking.springboot;

import java.io.IOException;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import cashking.core.Bank;
import cashking.core.User;
import cashking.core.UserAccount;
import cashking.persistance.UsersOverview;

@TestInstance(TestInstance.Lifecycle.PER_CLASS) 
public class CashkingServiceTest {
    
    private CashkingService cashkingService;
    private Bank saveBank;
    private UsersOverview uo;

    @BeforeEach
    public void setUp() {
        this.cashkingService = new CashkingService();
        
    }

    @BeforeAll
    public void saveBank() {
        this.uo = new UsersOverview("default");
        this.saveBank = new Bank();
        saveBank.setUsers(uo.restoreUsers());
        uo.clearFile();
    }

    @AfterAll
    public void returnBank(){
        try{
        this.uo.cleanSaveUsers(saveBank);
        } catch (IOException e){
            System.out.println("Failed to get bank");
        }
    }


    @Test
    public void testGetBalanceNotLoggedIn() {
        // Verify that getBalance throws IllegalStateException if no user is logged in
        Exception exception = assertThrows(IllegalStateException.class, () -> this.cashkingService.getBalance());
        assertEquals("Is not logged in", exception.getMessage());
    }

    @Test
    public void testGetBalanceLoggedIn() {
        // Mock user and set a specific balance
        User testUser = new User("12345578023", "password123", new UserAccount(150.0));
        cashkingService.user = testUser;  // Simulate user being logged in

        // Verify that getBalance returns the correct balance
        double balance = cashkingService.getBalance();
        assertEquals(150.0, balance);
    }

    @Test
    public void testDepositNotLoggedIn() {
        // Verify deposit throws an IllegalStateException if the user is not logged in
        Exception exception = assertThrows(IllegalStateException.class, () -> cashkingService.deposit(100.0));
        assertEquals("Is not logged in", exception.getMessage());
    }

    @Test
    public void testNewUser() throws IOException {
        String idNum = "12345678911";
        String password = "testPassword123";
    
        // Ensure that the user is created and added to the bank
        cashkingService.newUser(idNum, password);
    
        // Verify that the user has been added to the bank
        assertNotNull(cashkingService.getBank().getUser(idNum, password));
    
        // Check if the user account has the correct initial balance (0.0)
        User user = cashkingService.getBank().getUser(idNum, password);
        assertNotNull(user);
        assertEquals(0.0, user.getAccount().getBalance()); // Assert that the balance is initialized to 0.0
    }

    @Test 
    public void testDeposit() throws IOException {
        String idNum = "12345678912";
        String password = "testPassword121";
    
        // Ensure that the user is created and added to the bank
        cashkingService.newUser(idNum, password);
        cashkingService.logInUser(idNum, password);
        cashkingService.deposit(5.0);
    
        assertEquals(5.0, cashkingService.getBalance());
        Assertions.assertThrows(IllegalArgumentException.class, () -> cashkingService.deposit(-1));
    }

    @Test 
    public void testWithdraw() throws IOException {
        String idNum = "12345678913";
        String password = "testPassword124";
    
        // Ensure that the user is created and added to the bank
        cashkingService.newUser(idNum, password);
        cashkingService.logInUser(idNum, password);
        cashkingService.deposit(10.0);
        cashkingService.withdraw(5.0);
    
        assertEquals(5.0, cashkingService.getBalance());  // Assert that the balance is initialized to 5.0
        Assertions.assertFalse(() -> cashkingService.withdraw(-1));
        Assertions.assertFalse(() -> cashkingService.withdraw(100));

    }

    @Test
    public void testUpdateBank() throws IOException {
        
        String idNum = "12345678914";
        String password = "testPassword125";
        cashkingService.newUser(idNum, password); // Create new user
        cashkingService.logInUser(idNum, password); // Log in the user
    
        // Deposit some amount to the user's account
        cashkingService.deposit(10.0);
    
        // Mocking the save behavior of UsersOverview to ensure the call is made
        UsersOverview mockUsersOverview = mock(UsersOverview.class);
        cashkingService.usersOverview = mockUsersOverview; // Inject the mock into the service
    
        // Verify that cleanSaveUsers is called 
        assertDoesNotThrow(() -> cashkingService.updateBank());
        verify(mockUsersOverview, times(1)).cleanSaveUsers(any(Bank.class));
    }

    @Test
    public void testReinitialize(){
        Bank emptyBank = new Bank();
        try{
        uo.cleanSaveUsers(emptyBank);
        cashkingService.reInitialize();
        Assertions.assertEquals(emptyBank.getUsers(), cashkingService.getBank().getUsers());
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
