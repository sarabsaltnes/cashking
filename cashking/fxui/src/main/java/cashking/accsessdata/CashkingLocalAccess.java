package cashking.accsessdata;

import java.io.IOException;

import cashking.core.Bank;
import cashking.core.User;
import cashking.core.UserAccount;
import cashking.persistance.UsersOverview;

public class CashkingLocalAccess implements CashkingAccess {

    private UsersOverview usersOverview;
    private Bank bank;
    private User user;

    /**
     * Constructs a CashkingLocalAccess instance with the given file path to store and retrieve users.
     * 
     * @param filePath the file path used for loading and saving user data
     */
    public CashkingLocalAccess(String filePath){
        usersOverview = new UsersOverview(filePath);
        this.bank = new Bank();
        bank.setUsers(usersOverview.restoreUsers());
    }

    /**
     * Retrieves the current bank, including all users.
     * 
     * @return a new Bank instance with the current users 
     */
    @Override
    public Bank getBank() {
        Bank returnBank = new Bank();
        returnBank.setUsers(bank.getUsers());
        return returnBank;
    }


    /**
     * Saves bank data to the file.
     */
    @Override
    public void updateBank(){
        try{
        this.usersOverview.cleanSaveUsers(this.bank);
        } catch (IOException e){
            e.printStackTrace();
        }
    }


    /**
     * Retrieves the balance of the currently logged-in user's account.
     * 
     * @return the balance of the logged in user's account
     * @throws IllegalStateException if no user is logged in
     */
    @Override
    public double getBalance() {
        if (this.user == null){
            throw new IllegalStateException("Is not logged in");
        }
        return this.user.getAccount().getBalance();
    }

    /**
     * Adds a specified amount to the account of the currently logged-in user.
     * 
     * @param amount the amount to deposit
     * @throws IllegalStateException if saving the bank data to the file fails
     */
    @Override
    public void deposit(double amount) {
        this.user.getAccount().deposit(amount);
        try{
            usersOverview.cleanSaveUsers(bank);
        } catch (IOException e){
            throw new IllegalStateException("Failed to save bank to file");
        }
    }

    /**
     * Withdraws the specified amount from the currently logged-in user's account.
     * 
     * @param amount the amount to withdraw
     * @throws IllegalStateException if saving the bank data to the file fails
     */
    @Override
    public void withdraw(double amount) {
        this.user.getAccount().withdraw(amount);
        try{
            usersOverview.cleanSaveUsers(bank);
        } catch (IOException e){
            throw new IllegalStateException("Failed to save bank to file");
        }
    }

    /**
     * Method to log into a user with the given ID number and password
     * 
     * @param idNum the user's ID number
     * @param password the user's password
     * @throws IllegalArgumentException if the provided credentials are invalid
     */
    @Override
    public void logInUser(String idNum, String password) throws IllegalArgumentException{
        this.user = bank.getUser(idNum, password);
    }

    /**
     * Method to create a new user with the provided ID number and password
     * 
     * @param idNum the new user's ID number
     * @param password the new user's password
     * @return true if the user was successfully created
     * @throws IllegalArgumentException if a user with the given ID already exists in the bank
     */
    @Override
    public boolean newUser(String idNum, String password) {
        if (bank.containsUsername(idNum)){
            throw new IllegalArgumentException("User already exist in bank");
        }
        User newUser = new User(idNum, password, new UserAccount(0.0));
        this.user = newUser;
        bank.addUser(newUser);
        try{
        usersOverview.cleanSaveUsers(bank);
        } catch (IOException e){
            System.out.println("Failed to save bank to file");
        }
        return true;
    }

    /**
     * Reinitializes the bank by restoring users from the current storage file.
     * This is useful for resetting the bank's state.
     */
    @Override
    public void reInitialize() {
        this.bank = new Bank();
        bank.setUsers(usersOverview.restoreUsers());
    }
}
