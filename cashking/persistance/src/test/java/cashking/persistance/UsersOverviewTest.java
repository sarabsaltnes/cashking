package cashking.persistance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cashking.core.Bank;
import cashking.core.User;
import cashking.core.UserAccount;

public class UsersOverviewTest {
    
    private UsersOverview uo;
    private final static String testFilePath = "../persistance/testFile.json";
    private Bank bank;
    private Bank originalBank;


    /**
     * The tests use the same JSON file as the app.
     * 
     * Saving the bank already in the JSON file to be able to restore it after the tests.
     * This will keep the app persistent, even though the tests are using the same file as the actual app.
     */
    @BeforeEach
    public void setUp() {
        // Initializing the banks
        this.originalBank = new Bank();
        this.bank = new Bank();

        // Saving the bank already in the JSON file
        uo = new UsersOverview("default");
        List<User> savedUsers = uo.restoreUsers();
        originalBank.setUsers(savedUsers);
        uo.clearFile();

        // Creating a bank and adding a user with an account. Will use this user for the tests
        bank = new Bank();
        UserAccount account = new UserAccount(200.0);
        User user = new User("12345678910", "password123", account);
        bank.addUser(user);
        try {
            uo.cleanSaveUsers(bank);
        } catch (IOException e) {
            System.out.println("Could not save bank to file");
        }
    }


    /*
     * Restoring the bank that was in the JSON file before testing
     * 
     * Some of the test methods are generating new files. Deleting these to maintain a clean testing environment
     */
    @AfterEach
    public void restoreBank() {
        // Restoring the bank
        UsersOverview uo = new UsersOverview("default");
        try {
            uo.cleanSaveUsers(originalBank);
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        // Deleting the test file after each test
        File testFile = new File(testFilePath);
        if (testFile.exists()) {
            testFile.delete();
        }
    }


    @Test
    public void testUsersOverviewDefaultFilePath() {
        String defaultFilePath = "../persistance/testFile.json";
        UsersOverview defaultPath = new UsersOverview(defaultFilePath);
        assertEquals(defaultFilePath, defaultPath.getFilePath());
    }
        

    @Test
    public void testUsersOverviewNotDefaultFilePath() {
        String customFilePath = "../persistance/testFile.json";
        UsersOverview custom = new UsersOverview(customFilePath);
        assertEquals(customFilePath, custom.getFilePath());
    }
    

    @Test
    public void testCheckAndCreateFileThrowsException() {
        // Trying to use CashkingOverview on an invalid filePath -> Should throw an excpetion
        String invalidFilePath = "/?invalidPath/*<>";
        UsersOverview invalidUO = new UsersOverview(invalidFilePath);
        IOException e = Assertions.assertThrows(IOException.class, () -> {
            invalidUO.checkAndCreateFile();
        });
        Assertions.assertTrue(e.getMessage().contains("Could not create the directory for the file"));
    }


    @Test
    public void testRestoreUsersNotEmptyFile() {
        // The users in the bank is the following list
        List<User> usersBeforeSaving = bank.getUsers();

        // Saving the bank and restoring its users
        Boolean sucessfullySaved = true;
        try {
            uo.cleanSaveUsers(bank);
            List<User> usersAfterSaving = uo.restoreUsers();

            // Checking that the users are the same before and after saving the bank
            int i = 0;
            for (User user : usersAfterSaving) {
                if (!user.getIDnum().equals(usersBeforeSaving.get(i).getIDnum())) {
                    sucessfullySaved = false;
                    break;
                }
                if (!user.getPassword().equals(usersBeforeSaving.get(i).getPassword())) {
                    sucessfullySaved = false;
                    break;
                }
                if (!user.getAccount().equalsForAccount(usersBeforeSaving.get(i).getAccount())) {
                    sucessfullySaved = false;
                    break;
                }
            }
        }
        catch (IOException e) {
            System.out.println("Could not save the bank");
        }
        Assertions.assertTrue(sucessfullySaved);
    }


    @Test
    public void testRestoreUsersEmptyFile() {
        // Restoring users from a empty file -> Should return an empty list
        uo.clearFile();
        List<User> users = uo.restoreUsers();
        Assertions.assertTrue(users.isEmpty());
    }


    @Test
    public void testCleanSaveUsersNotEmptyBank() {
        // Bank should contain one user after the setUp method
        Assertions.assertEquals(1, bank.getUsers().size());

        // Writing a new bank to file
        UserAccount account2 = new UserAccount(50.0);
        User user2 = new User("11111111111", "password123", account2);
        bank.addUser(user2);
        try {
            uo.cleanSaveUsers(bank);
        }
        catch (IOException e) {
            System.out.println("Could not save bank to file");
        }

        // Checking that new size of the bank is two. If so: The user has sucessfully been saved to the bank
        Assertions.assertEquals(2, bank.getUsers().size());
    }


    @Test
    public void testCleanSaveUsersWithEmptyBank() {
        // Saving an empty bank -> Should get an empty list of users when trying to restore users from the saved, empty bank
        Bank emptyBank = new Bank();
        try {
            uo.cleanSaveUsers(emptyBank);
            List<User> users = uo.restoreUsers();
            Assertions.assertTrue(users.isEmpty(), "RestoredUsers should be an empty list, as the bank saved was empty");
        }
        catch (IOException e) {
            System.out.println("Could not save bank");
        }
    }
}
