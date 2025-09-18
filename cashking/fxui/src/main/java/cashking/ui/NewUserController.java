package cashking.ui;

import java.io.IOException;

import cashking.accsessdata.CashkingAccess;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NewUserController {
    
    @FXML private Stage stage;
    @FXML private Scene scene;
    @FXML private TextField typedIDnum;
    @FXML private TextField typedPassword;
    @FXML private TextArea feedbackBox;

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

            FXMLLoader loader = new FXMLLoader(getClass().getResource("CashkingApp.fxml"));
            Parent root = loader.load();

            CashkingController cc = loader.getController();

            // Create a new user
            String IDnum = typedIDnum.getText();
            if (cashkingAccess.getBank().containsUsername(IDnum)){
                feedbackBox.setText("User already exists in bank");
            }

            else{
                String password = typedPassword.getText();

                try {
                if (cashkingAccess.newUser(IDnum, password)){
                
                cc.setCashkingAccess(cashkingAccess);

                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
                }
                {
                    feedbackBox.setText("Failed to create new user. " +  "ID-number must be 11 numbers, and password must consist of at least 5 letters and a number");
                }
                }

                catch (Exception e){
                    feedbackBox.setText("Failed to create new user. " +  "ID-number must be 11 numbers, and password must consist of at least 5 letters and a number");
                    System.out.println(e.getMessage());
                }
            }
        }

        public void setCashkingAccess(CashkingAccess cashkingAccess){
        this.cashkingAccess = cashkingAccess;
        }
    }
