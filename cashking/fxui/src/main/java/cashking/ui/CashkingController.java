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


public class CashkingController {

    @FXML private Stage stage;
    @FXML private Scene scene;
    @FXML private TextField amountToDeposit;
    @FXML private TextField amountToWithdraw;
    @FXML private TextArea balance;
    @FXML private TextField Feedback;

    @FXML private Button depositButton;
    @FXML private Button withdrawButton;
    @FXML private Button checkBalanceButton;
    @FXML private Button clearButton;

    public CashkingAccess cashkingAccess;

    @FXML
    public void handleWithdraw() {

        try{
            Double amount = Double.valueOf(amountToWithdraw.getText());
            // Giving the user feedback if the amount is negative
            if (amount < 0.0) {
                Feedback.setText("Amount must be positive");
                return;
            }
        
            try {
                if (cashkingAccess.getBalance() < amount){
                    Feedback.setText("Insufficient funds");
                    return;
                }
                cashkingAccess.withdraw(amount);
                Feedback.setText("Withdrawal successfull");
                
            } catch (Exception e) {
                Feedback.setText("An error occured");
            }
            } catch (NumberFormatException e) {
            Feedback.setText("Invalid amount format");
        } 
    }
    

    @FXML
    public void handleDeposit() {

        try {
            Double amount = Double.valueOf(amountToDeposit.getText());
            if (amount < 0.0) {
                Feedback.setText("Amount must be positive");
                return;
            }           
            cashkingAccess.deposit(amount);

            Feedback.setText("Deposit done");

        } catch (NumberFormatException e) {
            Feedback.setText("Invalid amount format");
        } catch (Exception e) {
            Feedback.setText("An error occured");
        }
    }

    @FXML
    public void handleCheckBalance() {
        String balance = String.valueOf(cashkingAccess.getBalance());
        this.balance.setText(balance);
    }

    @FXML
    public void handleClear() {
        balance.clear();
        Feedback.clear();
        amountToDeposit.clear();
        amountToWithdraw.clear();
    }

    @FXML
        public void changeSceneMainPage(ActionEvent event) throws IOException {
            Parent root = FXMLLoader.load(CashkingApp.class.getResource("MainPage.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    public void setCashkingAccess(CashkingAccess cashkingAccess){
        this.cashkingAccess = cashkingAccess;
    }

}
