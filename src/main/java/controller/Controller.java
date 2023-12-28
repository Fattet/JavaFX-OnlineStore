package controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Data;

import java.io.IOException;



public class Controller
{
    private Data data;
    @FXML
    private VBox root;

    public Data getData()
    {
        return data;
    }

    //constructor
    public Controller()
    {
        data = new Data();
    }
    @FXML
    protected void handleItems(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/item-menu-view.fxml"));
        Parent newRoot = fxmlLoader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene newScene = new Scene(newRoot);

        stage.setScene(newScene);
    }

    @FXML
    protected void handleCustomers(ActionEvent event) throws IOException{
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/customer-menu.fxml"));
    Parent newRoot = fxmlLoader.load();

    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    Scene newScene = new Scene(newRoot);

    stage.setScene(newScene);
    }

    @FXML
    protected void handleOrders() {

    }

    public void handleAddItem(ActionEvent actionEvent) {
    }

    public void getItems(ActionEvent actionEvent) {
    }

    public void addCustomer(ActionEvent event) {
    }

    public void showCustomers(ActionEvent event) {
    }
}
