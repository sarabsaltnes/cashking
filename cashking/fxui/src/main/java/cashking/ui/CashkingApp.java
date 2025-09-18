package cashking.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CashkingApp extends Application {

    /**
     *  Method to launch the Cashking app
     * 
     * @param args not used in this app
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * A method called by JavaFX when the app is launched
     *
     * @param primaryStage  The main stage where the app's user interface will be shown
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("MainPage.fxml"));
        Parent parent = loader.load();
        primaryStage.setScene(new Scene(parent));
        primaryStage.show();
    }

}
