package cashking.ui;

import java.io.IOException;

import cashking.accsessdata.CashkingAccess;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private Stage stage;
    @FXML private Scene scene;
    @FXML private TextField IDnumTyped;
    @FXML private TextField passwordTyped;
    @FXML private TextArea feedbackBox;
    @FXML private Button cancelButton;
    @FXML private Button loginButton;

    public CashkingAccess cashkingAccess;

    @FXML
    public void changeSceneMainPage(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(CashkingApp.class.getResource("MainPage.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    @FXML
    public void changeSceneCashking(ActionEvent event) throws IOException {
        String IDnum = IDnumTyped.getText();
        String password = passwordTyped.getText();
        try{
            cashkingAccess.logInUser(IDnum,password);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("CashkingApp.fxml"));
            Parent root = loader.load();

            CashkingController cc = loader.getController();

            cc.setCashkingAccess(cashkingAccess);

            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
        catch (Exception e){
            feedbackBox.setText(e.getMessage());
        }
    }

    public void setCashkingAccess(CashkingAccess cashkingAccess){
        this.cashkingAccess = cashkingAccess;
    }
}
