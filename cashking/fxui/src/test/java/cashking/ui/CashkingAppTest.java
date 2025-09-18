package cashking.ui;

import java.io.IOException;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.testfx.framework.junit5.ApplicationTest;

import cashking.core.Bank;
import cashking.core.User;
import cashking.core.UserAccount;
import cashking.persistance.UsersOverview;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

@TestInstance(Lifecycle.PER_CLASS)
public class CashkingAppTest extends ApplicationTest {

    private MainPageController CCcontroller;
    private Parent root;
    private Scene scene;
    private FXMLLoader fxmlLoader;
    private Bank savedBank;
    private Bank testBank;
    private UsersOverview usersOverview;

    @BeforeAll
    private void createAndSaveBank(){
        this.usersOverview = new UsersOverview("default");
        try {
            savedBank = new Bank();
            testBank = new Bank();
            savedBank.setUsers(usersOverview.restoreUsers());
            User testUser = new User("12345678915", "pass345", new UserAccount(0.0));
            testBank.addUser(testUser);
            usersOverview.cleanSaveUsers(testBank);

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.fxmlLoader = new FXMLLoader(getClass().getResource("MainPage.fxml"));
        this.root = fxmlLoader.load();
        this.CCcontroller = fxmlLoader.getController();
        CCcontroller.reInitializeBank();
        if (CCcontroller == null){
            throw new RuntimeException("Controller could not load correctly");
        }
        this.scene = new Scene(root);
        stage.setScene(this.scene);
        stage.show();
    }

    @Test
    public void testSite(){
        Text text = lookup("#cashkingLabel").query();
        assertEquals("CASHKING", text.getText());
    }

    @Test
    public void testNewUser(){
        clickOn("#changeSceneNewUser");

        Text loginText = lookup("#newUser").query();
        assertEquals("New user:", loginText.getText());

        //Test making valid user
        clickOn("#typedIDnum").write("12345678912");
        clickOn("#typedPassword").write("valid123");
        clickOn("#changeSceneCashking");

        Text header = lookup("#header").query();
        assertEquals("CASHKING", header.getText());

        clickOn("#logOut");

        clickOn("#changeSceneNewUser");

        TextField typedIDnum = lookup("#typedIDnum").query();
        TextField typedPassword = lookup("#typedPassword").query();
        
        //Test making new user with used ID-number
        clickOn("#typedIDnum").write("12345678912");
        clickOn("#typedPassword").write("valid123");
        clickOn("#changeSceneCashking");
        TextArea feedbackBox = lookup("#feedbackBox").query();

        assertEquals("User already exists in bank", feedbackBox.getText());

        typedIDnum.clear();
        typedPassword.clear();

         //Test making user with invalid ID-number
        clickOn("#typedIDnum").write("123456789");
        clickOn("#typedPassword").write("valid1234");
        clickOn("#changeSceneCashking");

        assertEquals("Failed to create new user. ID-number must be 11 numbers, and password must consist of at least 5 letters and a number", feedbackBox.getText());

        typedIDnum.clear();
        typedPassword.clear();

        //Test making user with invalid password
        clickOn("#typedIDnum").write("12345678919");
        clickOn("#typedPassword").write("invalid");
        clickOn("#changeSceneCashking");
        assertEquals("Failed to create new user. ID-number must be 11 numbers, and password must consist of at least 5 letters and a number", feedbackBox.getText());

    }


    @Test
    public void checkFailedLogIn() throws IOException{
        clickOn("#changeSceneLogIn");

        Text text = lookup("#logIn").query();
        assertEquals("Log in:", text.getText());

        //Checks login with wrong ID-number
        clickOn("#IDnumTyped").write("12345678910");
        clickOn("#passwordTyped").write("pass345");
        clickOn("#loginButton");

        TextArea feedbackBox = lookup("#feedbackBox").query();

        assertEquals("Failed to log in. Please check password and ID-number", feedbackBox.getText());
        
        TextField IDnum = lookup("#IDnumTyped").query();
        TextField password = lookup("#passwordTyped").query();

        IDnum.clear();
        password.clear();

        //Test login, existing user with wrong password
        clickOn("#IDnumTyped").write("12345678915");
        clickOn("#passwordTyped").write("wrong123");
        clickOn("#loginButton");

        assertEquals("Failed to log in. Please check password and ID-number", feedbackBox.getText());
    }

    @Test
    public void checkCancel(){

        clickOn("#changeSceneLogIn");

        Text text = lookup("#logIn").query();
        assertEquals("Log in:", text.getText());

        clickOn("#cancelButton");

        Text text2 = lookup("#cashkingLabel").query();
        assertEquals("CASHKING", text2.getText());
    }

    @Test
    public void testCancel(){
        clickOn("#changeSceneNewUser");

        clickOn("#changeSceneMainPage");

        Text mainPageLogo = lookup("#cashkingLabel").query();
        assertEquals("CASHKING", mainPageLogo.getText());

    }

    @Test
    public void testLogInAndActions(){
        clickOn("#changeSceneLogIn");

        Text text = lookup("#logIn").query();
        assertEquals("Log in:", text.getText());

        clickOn("#IDnumTyped").write("12345678915");
        clickOn("#passwordTyped").write("pass345");
        clickOn("#loginButton");

        clickOn("#checkBalanceButton");

        TextArea balance = lookup("#balance").query();
        TextField amountToDeposit = lookup("#amountToDeposit").query();
        TextField amountToWithdraw = lookup("#amountToWithdraw").query();
        TextField feedBack = lookup("#Feedback").query();

        assertEquals("0.0", balance.getText());

        clickOn("#amountToDeposit").write("500");
        clickOn("#depositButton");

        clickOn("#checkBalanceButton");

        assertEquals("Deposit done", feedBack.getText());
        assertEquals("500.0", balance.getText());

        clickOn("#amountToWithdraw").write("300");
        clickOn("#withdrawButton");

        clickOn("#checkBalanceButton");
        assertEquals("Withdrawal successfull", feedBack.getText());
        assertEquals("200.0", balance.getText());

        clickOn("#clearButton");

        assertEquals("", feedBack.getText());
        assertEquals("", amountToDeposit.getText());
        assertEquals("", amountToWithdraw.getText());

        clickOn("#amountToDeposit").write("invalid");
        clickOn("#depositButton");

        assertEquals("Invalid amount format", feedBack.getText());

        clickOn("#amountToWithdraw").write("invalid");
        clickOn("#withdrawButton");

        assertEquals("Invalid amount format", feedBack.getText());

        clickOn("#clearButton");

        clickOn("#amountToDeposit").write("-5");
        clickOn("#depositButton");

        assertEquals("Amount must be positive", feedBack.getText());

        clickOn("#amountToWithdraw").write("-5");
        clickOn("#withdrawButton");

        assertEquals("Amount must be positive", feedBack.getText());
    }

    @AfterAll
    public void resetBank(){
        try{
            usersOverview.cleanSaveUsers(savedBank);
            CCcontroller.reInitializeBank();
        } catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}

