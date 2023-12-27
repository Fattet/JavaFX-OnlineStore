package controller;
import javafx.fxml.FXML;
import model.Data;

public class Controller
{
    private Data data;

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
    protected void handleItems() {

    }

    @FXML
    protected void handleCustomers() {

    }

    @FXML
    protected void handleOrders() {

    }
}
