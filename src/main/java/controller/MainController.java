package controller;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import model.Data;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import view.OnlineStore;

import java.io.IOException;

public class MainController
{
    private Data data;
    @FXML
    private VBox mainView;

    public Data getData()
    {
        return data;
    }

    //constructor
    public MainController()
    {
        data = new Data();
    }

    @FXML
    public void switchView(String targetView) {
        try {
            // Load the FXML for the target view
            FXMLLoader loader = new FXMLLoader(getClass().getResource(targetView));
            Parent targetViewRoot = loader.load();

            // Replace the content of the mainView with the content of the target view
            mainView.getChildren().setAll(targetViewRoot.getChildrenUnmodifiable());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    protected void handleItems() throws IOException {
        this.switchView("item-menu-view.fxml");
    }

    @FXML
    protected void handleCustomers() {

    }

    @FXML
    protected void handleOrders() {

    }


}
