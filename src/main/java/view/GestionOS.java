package view;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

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
    public void onClickSwitchAddItemScene(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/item-form.fxml", "Añadir artículo - OnlineStore");
    }

    @FXML
    public void handleAddItem(ActionEvent actionEvent) throws IOException {
        try {
            String itemCode = codeField.getText();
            String itemDescription = descriptionField.getText();
            float itemPrice = Float.parseFloat(priceField.getText());
            float itemShippingCost = Float.parseFloat(shippingCostField.getText());
            int itemPrepTime = Integer.parseInt(prepTimeField.getText());
            controller.getData().saveItem(itemCode, itemDescription, itemPrice, itemShippingCost, itemPrepTime);
            showAlert(AlertType.INFORMATION, "Información", "Artículo añadido con éxito");
            onClickSwitchItemScene(actionEvent);
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir datos a números.");
            showAlert(AlertType.ERROR, "Error", "Algún valor numérico es incorrecto, vuelva a intentarlo");
            // Manejar el error de conversión
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
            showAlert(AlertType.ERROR, "Error", "Ha habido un error tratando de añadir un nuevo artículo");
        }
    }

    @FXML
    public void onClickSwitchItemScene(ActionEvent event) throws IOException {
        switchScene(event, "/view/item-menu-view.fxml", "Gestión de artículos - OnlineStore");
    }

    @FXML
    public void onClickListItemsButton() throws IOException {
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
        stage.setTitle(" Lista de artículos - OnlineStore");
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


    public void onClickSwitchAddCustomerScene(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/customer-form.fxml", "Añadir cliente - OnlineStore");
    }
    @FXML
    public void handleAddCustomer(ActionEvent actionEvent) throws IOException {
        try {
            String customerName = nameField.getText();
            String customerAddress = addressField.getText();
            String customerNif = nifField.getText();
            String customerEmail = emailField.getText();
            String customerType = typeField.getValue();
            if (customerType.equals("Premium")) {
                controller.getData().saveCustomer(customerName, customerAddress, customerNif, customerEmail, true);
            } else {
                controller.getData().saveCustomer(customerName, customerAddress, customerNif, customerEmail, false);
            }
            showAlert(AlertType.INFORMATION, "Información", "Cliente añadido con éxito");
            onClickSwitchCustomerScene(actionEvent);
        } catch (NumberFormatException e) {
            showAlert(AlertType.ERROR, "Error", "Algún valor numérico es incorrecto, vuelva a intentarlo");
        } catch (Exception e) {
            showAlert(AlertType.ERROR, "Error", "Ha habido un error tratando de añadir un nuevo cliente");
        }
    }

    @FXML
    public void onClickListCustomerButton() {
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
    public void onClickListStdCustomerButton()  {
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
    public void onClickListPremiumCustomerButton() {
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

    public void onClickSwitchAddOrderScene(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/order-form.fxml", "Añadir pedido - OnlineStore");
    }

    @FXML
    public void handleAddOrder(ActionEvent actionEvent) throws IOException {
        try {
            String customerEmail = customerEmailField.getText();
            String itemCode = itemCodeField.getText();
            int quantity = Integer.parseInt(orderQuantityField.getText());


            Customer customer = getCustomerByEmail(customerEmail);
            Item item = getItemByCode(itemCode);


            controller.getData().saveOrder(customer, item, quantity);

            showAlert(AlertType.INFORMATION, "Información", "Pedido añadido con éxito");
            onClickComebackSceneOrders(actionEvent);
        } catch (DuplicateOrderIdException e) {
            showAlert(AlertType.ERROR, "Error", "Ha habido un error tratando de añadir un nuevo cliente");
        }
    }

    @FXML
    public void switchListOrdersScene(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/order-list.fxml"));
        Parent newRoot = fxmlLoader.load();

        Stage newStage = new Stage();
        newStage.setTitle("Mostrar pedidos - OnlineStore");

        Scene newScene = new Scene(newRoot, 640, 480);
        newStage.setScene(newScene);

        newStage.show();
    }

    @FXML
    private VBox ordersContainer;

    @FXML
    private TextField emailSearchField;

    @FXML
    public void onClickListPendingOrdersButton() {
        String email = emailSearchField.getText();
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
    public void onClickListSentOrdersButton() {
        String email = emailSearchField.getText();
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

    //Alertas
    private static void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}



