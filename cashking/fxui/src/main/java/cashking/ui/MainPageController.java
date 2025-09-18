package cashking.ui;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import cashking.accsessdata.CashkingAccess;
import cashking.accsessdata.CashkingLocalAccess;
import cashking.accsessdata.CashkingRemoteAccess;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainPageController {

    public CashkingAccess cashkingAccess;
    private boolean remote;

    @FXML private Stage stage;
    @FXML private Scene scene;

    /**
     * Using data from the JSON file to restore the bank
     */
    public void initialize() {
        setAccessType(false);
    }

    /**
     * Method to switch to the login page
     * Trying to add the bank of this MainPageController object to the login page
     * 
     * @param event
     * @throws IOException
     */
    public void changeSceneLogIn(ActionEvent event) throws IOException{

        FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginPage.fxml"));
        Parent root = loader.load();

        LoginController lc = loader.getController();
        lc.setCashkingAccess(cashkingAccess);
        
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Method to switch to a page to create a new user
     * 
     * @param event
     * @throws IOException
     */
    public void changeSceneNewUser(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("NewUser.fxml"));
        Parent root = loader.load();

        NewUserController nuc = loader.getController();
        nuc.setCashkingAccess(cashkingAccess);

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }



    /**
     * Sets the field cashkingAccess to a new CashkingRemoteAccess object if possible. If not possible, 
     * sets the cashkingAccess to a new CashkingLocalAccess object.
     * @param override false if we want to try to use the remote access, true if we want to use the local access. 
     */
    public void setAccessType(boolean override) {
    this.remote = false;
    try {
        URL url = new URL("http://localhost:8080/api/bank");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        // Set request method, e.g., GET, POST, etc.
        connection.setRequestMethod("GET");

        // Connect to the URL
        connection.connect();

        // Check the response code
        int responseCode = connection.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
        this.remote = true;
        }
        // Disconnect after checking
        connection.disconnect();
        } catch (IOException exception) {
        System.out.println("Error occured fetching remote bank");
        }
        try {
        if (remote && !override) {
            cashkingAccess = new CashkingRemoteAccess();
            System.out.println("Successfully fetched bank, using remote access");
        } else {
            cashkingAccess = new CashkingLocalAccess("../persistance/cashking.json");
            System.out.println("Using local access");
        }
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    public void reInitializeBank(){
        cashkingAccess.reInitialize();
    }
}
