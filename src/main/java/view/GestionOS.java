package view;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

import controller.Controller;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Customer;
import model.Item;
import model.Order;
import utils.DuplicateOrderIdException;
import utils.ValueIsEmptyException;
import javafx.scene.control.ComboBox;


public class GestionOS {

    Controller controller = new Controller();

    // Método para cambiar escena
    @FXML
    protected void switchScene(ActionEvent event, String fxml, String title) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Parent newRoot = fxmlLoader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(title);
        Scene newScene = new Scene(newRoot, 640, 480);

        stage.setScene(newScene);
    }

    // Acciones del menú principal
    @FXML
    protected void handleItems(ActionEvent event) throws IOException {
        switchScene(event, "/view/item-menu-view.fxml", "Gestión de artículos - OnlineStore");
    }

    @FXML
    protected void handleCustomers(ActionEvent event) throws IOException {
        switchScene(event, "/view/customer-menu.fxml", "Gestión de clientes - OnlineStore");
    }

    @FXML
    protected void handleOrders(ActionEvent event) throws IOException {
        switchScene(event, "/view/order-menu.fxml", "Gestión de pedidos - OnlineStore");
    }

    // Método para vovler al menú principal
    @FXML
    public void onClickComebackScene(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(OnlineStore.class.getResource("main-menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(" Menú principal - OnlineStore");
        stage.setScene(scene);
    }


    //Acciones sobre artículos
    @FXML
    private TextField codeField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField shippingCostField;

    @FXML
    private TextField prepTimeField;

    @FXML
    public void handleAddItem(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/item-form.fxml", "Añadir artículo - OnlineStore");
        try {
            String itemCode = codeField.getText();
            String itemDescription = descriptionField.getText();
            float itemPrice = Float.parseFloat(priceField.getText());
            float itemShippingCost = Float.parseFloat(shippingCostField.getText());
            int itemPrepTime = Integer.parseInt(prepTimeField.getText());
            controller.getData().saveItem(itemCode, itemDescription, itemPrice, itemShippingCost, itemPrepTime);
            System.out.println("Articulo añadido con éxito");
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir datos a números.");
            // Manejar el error de conversión
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());

        }

    }

    @FXML
    public void onClickSwitchItemScene(ActionEvent event) throws IOException {
        switchScene(event, "/view/item-menu-view.fxml", "Gestión de artículos - OnlineStore");

    }

    @FXML
    public void onClickListItemsButton(ActionEvent actionEvent) throws IOException {
        List<Item> itemList = controller.getData().getItemList();
        List<String> itemStringList = new ArrayList<>();
        for (Item item : itemList) {
            itemStringList.add(item.toString());
        }
        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(itemStringList));

        StackPane root = new StackPane();
        root.getChildren().add(listView);
        Scene scene = new Scene(root, 640, 480);
        Stage stage = new Stage();
        stage.setTitle(" Lista de artículos ");
        stage.setScene(scene);
        stage.show();
    }

    public Item getItemByCode(String code) {
        List<Item> itemList = controller.getData().getItemList();
        for (Item item : itemList) {
            if (item.getCode().equalsIgnoreCase(code)) {
                return item;
            }
        }
        return null;
    }


    //Acciones sobre clientes
    @FXML
    private TextField nameField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField nifField;

    @FXML
    private TextField emailField;

    @FXML
    private ComboBox<String> typeField;

    @FXML
    public void handleAddCustomer(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/customer-form.fxml", "Añadir cliente - OnlineStore");
        try {
            String customerName = nameField.getText();
            String customerAddress = addressField.getText();
            String customerNif = nifField.getText();
            String customerEmail = emailField.getText();
            String customerType = typeField.getValue();
            if (customerType == "Premium") {
                controller.getData().saveCustomer(customerName, customerAddress, customerNif, customerEmail, false);
            } else {
                controller.getData().saveCustomer(customerName, customerAddress, customerNif, customerEmail, true);
            }
            System.out.println("Cliente añadido con éxito");

        } catch (NumberFormatException e) {
            System.out.println("Error al convertir datos a números.");
            // Manejar el error de conversión
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());

        }
    }

    @FXML
    public void onClickListCustomerButton(ActionEvent actionEvent) throws IOException {
        List<Customer> customerList = controller.getData().getCustomerList();
        List<String> customerStringList = new ArrayList<>();
        for (Customer customer : customerList) {
            customerStringList.add(customer.toString());
        }
        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(customerStringList));

        StackPane root = new StackPane();
        root.getChildren().add(listView);
        Scene scene = new Scene(root, 640, 480);
        Stage stage = new Stage();
        stage.setTitle(" Lista de Clientes ");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void onClickListStdCustomerButton(ActionEvent actionEvent) throws IOException {
        List<Customer> customerList = controller.getData().getCustomerList();

        List<String> customerStringList = new ArrayList<>();
        for (Customer customer : customerList) {
            if (customer.customerType().equals("S")) {
                customerStringList.add(customer.toString());
            }
        }
        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(customerStringList));

        StackPane root = new StackPane();
        root.getChildren().add(listView);
        Scene scene = new Scene(root, 640, 480);
        Stage stage = new Stage();
        stage.setTitle(" Lista de Clientes Estándar");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void onClickListPremiumCustomerButton(ActionEvent actionEvent) throws IOException {
        List<Customer> customerList = controller.getData().getCustomerList();

        List<String> customerStringList = new ArrayList<>();
        for (Customer customer : customerList) {
            if (customer.customerType().equals("P")) {
                customerStringList.add(customer.toString());
            }
        }
        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(customerStringList));

        StackPane root = new StackPane();
        root.getChildren().add(listView);
        Scene scene = new Scene(root, 640, 480);
        Stage stage = new Stage();
        stage.setTitle(" Lista de Clientes Estándar");
        stage.setScene(scene);
        stage.show();
    }

    public Customer getCustomerByEmail(String email) {
        List<Customer> customerList = controller.getData().getCustomerList();
        for (Customer customer : customerList) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                return customer;
            }
        }
        return null;
    }

    @FXML
    public void onClickSwitchCustomerScene(ActionEvent event) throws IOException {
        switchScene(event, "/view/customer-menu.fxml", "Gestión de clientes - OnlineStore");
    }


    //Acciones sobre pedidos
    @FXML
    private TextField customerEmailField;

    @FXML
    private TextField itemCodeField;

    @FXML
    private TextField orderQuantityField;

    @FXML
    public void handleAddOrder(ActionEvent actionEvent) throws IOException {

        switchScene(actionEvent, "/view/order-form.fxml", "Añadir pedido - OnlineStore");
        try {
            String customerEmail = customerEmailField.getText();
            String itemCode = itemCodeField.getText();
            int quantity = Integer.parseInt(orderQuantityField.getText());


            Customer customer = getCustomerByEmail(customerEmail);
            Item item = getItemByCode(itemCode);


            controller.getData().saveOrder(customer, item, quantity);

            System.out.println("Pedido añadido con éxito");

        } catch (DuplicateOrderIdException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void switchListOrdersbyCustomerScene(ActionEvent event) throws IOException {
        switchScene(event, "/view/order-list.fxml", "Mostrar pedidos - OnlineStore");
    }

    @FXML
    private VBox ordersContainer;

    @FXML
    public void onClickListPendingOrdersButton(ActionEvent event) {
        String email = codeField.getText();
        List<Order> orderList = controller.getData().getOrdersList();
        List<String> orderListToString = new ArrayList<>();

        ordersContainer.getChildren().clear();

        if (email.isEmpty()) {
            for (Order order : orderList) {
                if (!order.orderIsSent()) {
                    orderListToString.add(order.toString());
                }
            }
        } else {
            for (Order order : orderList) {
                if (order.getCustomer().getEmail().equalsIgnoreCase(email) && !order.orderIsSent()) {
                    orderListToString.add(order.toString());
                }
            }
        }

        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderListToString));

        ordersContainer.getChildren().add(listView);
    }

    @FXML
    public void onClickListSentOrdersButton(ActionEvent event) {
        String email = codeField.getText();
        List<Order> orderList = controller.getData().getOrdersList();
        List<String> orderListToString = new ArrayList<>();

        ordersContainer.getChildren().clear();

        if (email.isEmpty()) {
            for (Order order : orderList) {
                if (order.orderIsSent()) {
                    orderListToString.add(order.toString());
                }
            }
        } else {
            for (Order order : orderList) {
                if (order.getCustomer().getEmail().equalsIgnoreCase(email) && order.orderIsSent()) {
                    orderListToString.add(order.toString());
                }
            }
        }

        ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderListToString));

        ordersContainer.getChildren().add(listView);
    }

    @FXML
    public void onClickComebackSceneOrders(ActionEvent event) throws IOException {
        switchScene(event, "/view/order-menu.fxml", "Gestión de pedidos - OnlineStore");

    }
}



