package cashking.springboot;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;

import cashking.core.UserAccount;
import cashking.core.Bank;
import cashking.core.User;


@WebMvcTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS) // To be able to use @beforeAll non static
@ContextConfiguration(classes = { CashkingController.class, CashkingService.class })
@AutoConfigureMockMvc
public class CashkingApplicationTest {
    
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CashkingService cashkingService;


    @Test
    public void contextLoads() throws Exception {
        assertNotNull(cashkingService);
    }

    
    @Test
    public void testNewBank() throws Exception {
        Bank mockBank = new Bank();
        Mockito.when(cashkingService.getBank()).thenReturn(mockBank);

        // Execute GET-request as /api/bank is a GET-endpoint
        mockMvc.perform(MockMvcRequestBuilders.get("/api/bank")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testUpdateBankSuccess() throws Exception {
        Bank bank = new Bank(); 
        ObjectMapper objectMapper = new ObjectMapper();
        String bankJson = objectMapper.writeValueAsString(bank);

        // Mock the updateBank call to simulate a successful operation
        Mockito.doNothing().when(cashkingService).updateBank();

        // Perform the POST request with the JSON content
        mockMvc.perform(MockMvcRequestBuilders.post("/api/update")
            .contentType(MediaType.APPLICATION_JSON)
            .content(bankJson)  // Include JSON content to match @RequestBody
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.content().string("Bank updated"));
    }

    @Test
    public void testGetBankContent() throws Exception {
        Bank mockBank = new Bank();
        User mockUser = new User("12345678901", "password123", new UserAccount(500.0));
        mockBank.addUser(mockUser);
    
        Mockito.when(cashkingService.getBank()).thenReturn(mockBank);
    
        mockMvc.perform(MockMvcRequestBuilders.get("/api/bank")
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.users[0].idnum").value("12345678901"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.users[0].account.balance").value(500.0));
    }

    @Test
    public void testLogInSuccess() throws Exception {
        // Mock logInUser with no exception for success scenario
        Mockito.doNothing().when(cashkingService).logInUser("12341234122", "passord123");

        mockMvc.perform(MockMvcRequestBuilders.get("/api/logIn/12341234122/passord123")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Logged in successfully"));
    }

    @Test
    public void testLogInFailure() throws Exception {
        // Simulate an exception when logging in with incorrect credentials
        Mockito.doThrow(new IllegalArgumentException("Wrong username or password"))
                .when(cashkingService).logInUser("12341234122", "wrongpassword");

        mockMvc.perform(MockMvcRequestBuilders.get("/api/logIn/12341234122/wrongpassword")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isUnauthorized())
                .andExpect(MockMvcResultMatchers.content().string("Wrong username or password"));
    }

    @Test
    public void testGetBalance() throws Exception {
        Mockito.when(cashkingService.getBalance()).thenReturn(100.0);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/balance")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("100.0"));
    }

    @Test
    public void testWithdrawSuccess() throws Exception {
        Mockito.when(cashkingService.withdraw(50.0)).thenReturn(true);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/withdraw/50")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Withdrawal done"));
    }

    @Test
    public void testWithdrawFailure() throws Exception {
        Mockito.when(cashkingService.withdraw(150.0)).thenThrow(new IllegalStateException("Insufficient funds"));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/withdraw/150")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isForbidden())
                .andExpect(MockMvcResultMatchers.content().string("Insufficient funds"));
    }

    @Test
    public void testWithdrawNotLoggedIn() throws Exception {
        Mockito.when(cashkingService.withdraw(50.0)).thenThrow(new IllegalStateException("Is not logged in"));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/withdraw/50")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isForbidden())
                .andExpect(MockMvcResultMatchers.content().string("Is not logged in"));
    }

    @Test
    public void testDepositSuccess() throws Exception {
        Mockito.when(cashkingService.deposit(100.0)).thenReturn(true);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/deposit/100")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Deposit done"));
    }

    @Test
    public void testDepositInvalidAmountFormat() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/deposit/xyz")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isBadRequest())
                .andExpect(MockMvcResultMatchers.content().string("Invalid amount format"));
    }

    @Test
    public void testDepositNegativeAmount() throws Exception {
        // Simulate a failure due to negative amount
        Mockito.when(cashkingService.deposit(-100.0))
                .thenThrow(new IllegalStateException("Amount must be positive"));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/deposit/-100")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isForbidden())
                .andExpect(MockMvcResultMatchers.content().string("Amount must be positive"));
    }


    @Test
    public void testNewUserSuccess() throws Exception {
        // Mock newUser with no exception for success scenario
        Mockito.doNothing().when(cashkingService).newUser("12345678901", "newpass123");

        mockMvc.perform(MockMvcRequestBuilders.post("/api/new/user/12345678901/newpass123")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Logged in successfully"));
    }

    @Test
    public void testNewUserFailureExistingUser() throws Exception {
        // Simulate failure when attempting to create a user that already exists
        Mockito.doThrow(new IOException("User already exists")).when(cashkingService)
                .newUser("12345678901", "newpass123");

        mockMvc.perform(MockMvcRequestBuilders.post("/api/new/user/12345678901/newpass123")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isUnauthorized())
                .andExpect(MockMvcResultMatchers.content().string("User already exists"));
    }

    @Test
    public void testCheckLoggedInThrowsExceptionWhenUserIsNull() throws Exception {
        // Ensure no user is logged in
        this.cashkingService.user = null;
        Mockito.when(cashkingService.getBalance()).thenThrow(new IllegalStateException("Is not logged in"));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/balance")
        .accept(MediaType.APPLICATION_JSON))
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().string("Is not logged in"));
    }

    @Test
    public void testCheckLoggedInDoesNotThrowWhenUserIsNotNull() {
        // Log in the mock user by setting it directly
        // Set a mock user to simulate a logged-in state
        User mockUser = new User("12345678901", "mock123", new UserAccount(100.0));
        cashkingService.user = mockUser;

        // Ensure no exception is thrown when calling getBalance()
        assertDoesNotThrow(() -> cashkingService.getBalance());
    }

    @Test
    public void testReInitialize() throws Exception{
        Mockito.doNothing().when(cashkingService).reInitialize();

        mockMvc.perform(MockMvcRequestBuilders.post("/api/reinitialize")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Bank reInitialized"));
    }
}
