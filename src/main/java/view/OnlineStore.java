package view;

import controller.MainController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class OnlineStore extends Application {

    private MainController mainController;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(OnlineStore.class.getResource("main-menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        mainController = fxmlLoader.getController();
        stage.setTitle(" Menú principal - OnlineStore");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}