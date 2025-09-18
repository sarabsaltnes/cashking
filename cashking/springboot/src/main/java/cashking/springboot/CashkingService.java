package cashking.springboot;


import java.io.IOException;

import org.springframework.stereotype.Service;

import cashking.core.Bank;
import cashking.core.User;
import cashking.core.UserAccount;
import cashking.persistance.UsersOverview;

@Service
public class CashkingService {
    
    public UsersOverview usersOverview;
    public Bank bank;
    public User user;

    /**
     * Constructor for CashkingService
     * Initializes the service by setting up the bank and restoring saved users.
     */
    public CashkingService() {
        this.usersOverview = new UsersOverview("default");
        this.bank = new Bank();
        bank.setUsers(usersOverview.restoreUsers()); //sets the bank to contain all the users already saved to the file
    }

    /**
     * Retrieves the bank instance managed by this service.
     * 
     * @return the current Bank instance
     */
    public Bank getBank() {
        return this.bank;
    }

    /**
     * Gets the balance of the currently logged-in user's account.
     *
     * @return the current balance of the logged-in user's account
     */
    public double getBalance() {
        checkLoggedIn();
        return this.user.getAccount().getBalance();
    }

    /**
     * Deposits a specified amount to the logged-in user's account and saves the update.
     *
     * @param amount the amount to deposit
     * @return true if the deposit was successful; false if there was an error saving
     */
    public boolean deposit(double amount) {
        checkLoggedIn();
        this.user.getAccount().deposit(amount);
        try {
            this.usersOverview.cleanSaveUsers(bank);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

     /**
     * Withdraws a specified amount from the logged-in user's account and saves the update.
     *
     * @param amount the amount to withdraw
     * @return true if the withdrawal was successful; false if there was an error saving or if the balance was insufficient
     */
    public boolean withdraw(double amount){
        checkLoggedIn();
        try {
            this.user.getAccount().withdraw(amount);
            this.usersOverview.cleanSaveUsers(bank);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates the bank data by saving all users.
     *
     * @throws IOException if there is an error saving data to storage
     */
    public void updateBank() throws IOException{
        usersOverview.cleanSaveUsers(this.bank);
    }

    /**
     * Logs in a user by verifying the provided ID number and password.
     *
     * @param idNum the user's ID number
     * @param password the user's password
     * @throws IllegalArgumentException if the login credentials are invalid
     */
    public void logInUser(String idNum, String password) throws IllegalArgumentException {
        this.user = bank.getUser(idNum, password);
    }

    /**
     * Checks if a user is currently logged in. Throws an exception if not.
     *
     * @throws IllegalStateException if no user is logged in
     */
    public void checkLoggedIn() {
        if (this.user == null){
            throw new IllegalStateException("Is not logged in");
        }
    }

    /**
     * Creates a new user with the provided ID number and password and initializes their account.
     *
     * @param idNum the new user's ID number
     * @param password the new user's password
     * @throws IOException if there is an error saving the new user data
     */
    public void newUser(String idNum, String password) throws IOException{
        this.user = new User(idNum, password, new UserAccount(0.0));
        bank.addUser(user);
        usersOverview.cleanSaveUsers(bank);
    }

    /**
     * Reinitializes the bank by restoring all users from storage.
     */
    public void reInitialize(){
        try{
        this.bank.setUsers(usersOverview.restoreUsers());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}