package cashking.springboot;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cashking.core.Bank;


@RestController
@RequestMapping ("/api")
public class CashkingController {
    
    private CashkingService cashkingService;


    /**
     * Constructs a CashkingController with a CashkingService instance.
     * 
     * @param cashkingService the service managing bank and user operations
     */
    @Autowired
    public CashkingController(CashkingService cashkingService) {
        this.cashkingService = cashkingService;
    }


    /**
     * Endpoint to retrieve the bank instance with all user data.
     *
     * @return ResponseEntity containing the Bank instance and HTTP status OK
     */
    @GetMapping(path = "/bank")
    public ResponseEntity<Bank> newBank(){
        Bank bank = cashkingService.getBank();
        return new ResponseEntity<>(bank, HttpStatus.OK);
    }


    /**
     * Endpoint to log in a user with ID-number and password.
     *
     * @param userID the ID number of the user
     * @param password the user's password
     * @return ResponseEntity with a success message and HTTP status OK if login is successful;
     *         otherwise, an error message with HTTP status UNAUTHORIZED
     */
    @GetMapping(path = "/logIn/{userID}/{password}")
    public ResponseEntity<String> logIn(@PathVariable("userID") String userID, @PathVariable("password") String password){
        try {
            cashkingService.logInUser(userID, password);
            return new ResponseEntity<>("Logged in successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Endpoint to retrieve the balance of the currently logged-in user.
     *
     * @return String containing the user's balance if logged in; otherwise, an error message
     */
    @GetMapping(path = "/balance")
    public ResponseEntity<String> getBalance() {
        try {
            return new ResponseEntity<>(String.valueOf(cashkingService.getBalance()), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }


    /**
     * Endpoint to withdraw a specified amount from the logged-in user's account.
     *
     * @param amount the amount to withdraw
     * @return ResponseEntity with a success message and HTTP status OK if withdrawal is successful;
     *         otherwise, an error message with appropriate HTTP status
     */
    @PostMapping(path = "/withdraw/{amount}")
    public ResponseEntity<String> withdraw(@PathVariable("amount") String amount) {
        try{
            amount = amount.replace(",", ".");
            if (cashkingService.withdraw(Double.parseDouble(amount))) {
                return new ResponseEntity<String>("Withdrawal done", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Failed to save users after withdrawal", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.FORBIDDEN);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>("Invalid amount format", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Endpoint to update the bank data
     *
     * @param bank the Bank instance containing updated data
     * @return ResponseEntity with a success message and HTTP status OK if update is successful;
     *         otherwise, an error message with HTTP status BAD_REQUEST
     */
    @PostMapping(path = "/update")
    public ResponseEntity<String> updateBank(){
        try {
            cashkingService.updateBank();
            return new ResponseEntity<>("Bank updated", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to save bank", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Endpoint to deposit a specified amount into the logged-in user's account.
     *
     * @param amount the amount to deposit
     * @return ResponseEntity with a success message and HTTP status OK if deposit is successful;
     *         otherwise, an error message with appropriate HTTP status
     */
    @PostMapping(path = "/deposit/{amount}")
    public ResponseEntity<String> deposit(@PathVariable("amount") String amount) {
        
        try{
            amount = amount.replace(",", ".");
            if (cashkingService.deposit(Double.parseDouble(amount))) {
                return new ResponseEntity<String>("Deposit done", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Failed to save users after deposit", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.FORBIDDEN);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>("Invalid amount format", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Endpoint to create a new user.
     *
     * @param userID the new user's ID number
     * @param password the new user's password
     * @return ResponseEntity with a success message and HTTP status OK if user creation is successful;
     *         otherwise, an error message with HTTP status UNAUTHORIZED
     */
    @PostMapping(path = "/new/user/{userID}/{password}")
    public ResponseEntity<String> newUser(@PathVariable("userID") String userID, @PathVariable("password") String password){
        try {
            cashkingService.newUser(userID, password);
            return new ResponseEntity<>("Logged in successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Endpoint to reinitialize the bank by restoring all users from storage.
     *
     * @return ResponseEntity with a success message and HTTP status OK if reinitialization is successful;
     *         otherwise, an error message with HTTP status BAD_REQUEST
     */
    @PostMapping(path = "/reinitialize")
    public ResponseEntity<String> reInitialize(){
        try {
            cashkingService.reInitialize();
            return new ResponseEntity<>("Bank reInitialized", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to save bank", HttpStatus.BAD_REQUEST);
        }
    }
}