package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import view.OnlineStore;

import java.io.IOException;

public class ItemController {

    @FXML
    private VBox secondView;

    @FXML
    private void onSwitchButtonClick() {
        // Call the switchView method of the main controller
        MainController mainController = getMainController();
        if (mainController != null) {
            mainController.switchView("MainView.fxml");
        }
    }

    private MainController getMainController() {
        // Get the main controller from the FXMLLoader's namespace
        return secondView.getScene().getFXMLLoader().getController();
    }
    @FXML
    protected void addItem() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(OnlineStore.class.getResource("main-menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = new Stage();
        stage.setTitle("OnlineStore - Menú principal");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void showItems() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(OnlineStore.class.getResource("main-menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = new Stage();
        stage.setTitle("OnlineStore - Menú principal");
        stage.setScene(scene);
        stage.show();
    }
}
