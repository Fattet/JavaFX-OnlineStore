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
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Customer;
import model.Item;
import model.Order;
import org.hibernate.engine.spi.ActionQueue;
import utils.DuplicateOrderIdException;
import utils.ValueIsEmptyException;
import javafx.scene.control.ComboBox;


public class GestionOS
{

    Scanner keyboard = new Scanner(System.in);

    Controller controller = new Controller();

    void menu() {
        boolean leave = false;
        char action;

        do {
            action = askManagement();
            while (action == 'A') {
                action = askManagement();
            }

            switch (action) {
                case '1':
                    action = askAction('1');
                    while (action == 'A') {
                        action = askAction('1');
                    }

                    switch (action) {
                        case '1':
                            addItemHandler();
                            break;
                        case '2':
                            List<Item> itemList = controller.getData().getItemList();
                            System.out.println("\n<------------Lista de Artículos------------->");
                            System.out.println(itemList);
                            System.out.println("<----------------------------->");
                            break;
                        case '0':
                            break;
                    }

                    break;
                case '2':
                    action = askAction('2');

                    while (action == 'A') {
                        action = askAction('2');
                    }

                    switch (action) {
                        case '1':
                            addCustomerHandler(null);
                            break;
                        case '2':
                            List<Customer> customerList = controller.getData().getCustomerList();
                            if (customerList.isEmpty()) {
                                System.out.println("\nNo se han encontrado clientes");
                            } else {
                                System.out.println("\n<------------Lista de Clientes------------->");
                                System.out.println(customerList);
                                System.out.println("<----------------------------->");
                            }
                            break;
                        case '3':
                            List<Customer> stdCustomerList = controller.getData().getStdCustomerList();
                            if (stdCustomerList.isEmpty()) {
                                System.out.println("\nNo se han encontrado clientes estándar");
                            } else {
                                System.out.println("\n<------------Lista de Clientes Estándar------------->");
                                System.out.println(stdCustomerList);
                                System.out.println("<----------------------------->");
                            }
                            break;
                        case '4':
                            List<Customer> premiumCustomerList = controller.getData().getPremiumCustomerList();
                            if (premiumCustomerList.isEmpty()) {
                                System.out.println("\nNo se han encontrado clientes premium");
                            } else {
                                System.out.println("\n<------------Lista de Clientes Premium------------->");
                                System.out.println(premiumCustomerList);
                                System.out.println("<----------------------------->");
                            }
                            break;
                        case '0':
                            break;
                    }

                    break;
                case '3':
                    action = askAction('3');

                    while (action == 'A') {
                        action = askAction('3');
                    }

                    switch (action) {
                        case '1':
                            addOrderHandler();
                            break;
                        case '2':
                            List<Order> pendingOrders = showPendingOrdersHandler();
                            if (pendingOrders.isEmpty()) {
                                System.out.println("\nNo se han encontrado pedidos pendientes");
                            } else {
                                System.out.println("\n<---------Pedidos pendientes--------->");
                                System.out.println(pendingOrders);
                                System.out.println("<-------------------------------------->");
                            }
                            break;
                        case '3':
                            List<Order> sentOrders = showSentOrdersHandler();
                            if (sentOrders.isEmpty()) {
                                System.out.println("\nNo se han encontrado pedidos enviados");
                            } else {
                                System.out.println("\n<----------Pedidos enviados---------->");
                                System.out.println(sentOrders);
                                System.out.println("<-------------------------------------->");
                            }
                            break;
                        case '4':
                            deleteOrderHandler();
                            break;
                        case '0':
                            break;
                    }

                    break;
                case '0':
                    leave = true;
            }
        } while (!leave);
    }

    @FXML
    protected void handleItems(ActionEvent event) throws IOException {
        switchScene(event, "/view/item-menu-view.fxml");

    }

    @FXML
    protected void handleCustomers(ActionEvent event) throws IOException{
        switchScene(event, "/view/customer-menu.fxml");
    }

    @FXML
    protected void handleOrders(ActionEvent event) throws IOException {
        switchScene(event, "/view/order-menu.fxml");
    }

    @FXML
    protected void switchScene(ActionEvent event, String fxml) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Parent newRoot = fxmlLoader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene newScene = new Scene(newRoot, 640, 480);

        stage.setScene(newScene);
    }

    @FXML
    public void onClickComebackScene(ActionEvent event) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(OnlineStore.class.getResource("main-menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 480);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(" Menú principal - OnlineStore");
        stage.setScene(scene);
    }
    @FXML
    private TextField code;

    @FXML
    private TextField description;

    @FXML
    private TextField priceField;

    @FXML
    private TextField shippingCostField;

    @FXML
    private TextField prepTimeField;
    @FXML
    public void handleAddItem(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "/view/item-form.fxml");
        try {
        String itemCode = code.getText();
        String itemDescription = description.getText();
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

    public void onClickSwitchItemScene(ActionEvent event) throws IOException {
        switchScene(event, "/view/item-menu-view.fxml");

    }
    @FXML
    public void onClickListItemsButton(ActionEvent actionEvent) throws IOException{
        List<Item> itemList = controller.getData().getItemList();
        List<String> itemStringList = new ArrayList<>();
        for (Item item: itemList) {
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

    @FXML

    private TextField customerEmailField;

    @FXML
    private TextField itemCodeField;

    @FXML
    private TextField orderQuantityField;

    @FXML
    public void handleAddOrder(ActionEvent actionEvent) throws IOException {

        switchScene(actionEvent, "/view/order-form.fxml");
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

        private TextField name;

            @FXML
            private TextField address;

            @FXML
            private TextField nif;

            @FXML
            private TextField email;

            @FXML
            private ComboBox<String> type;
            @FXML
            public void handleAddCustomer (ActionEvent actionEvent) throws IOException {
                switchScene(actionEvent, "/view/customer-form.fxml");
                try {
                    String customerName = name.getText();
                    String customerAddress = address.getText();
                    String customerNif = nif.getText();
                    String customerEmail = email.getText();
                    String customerType = type.getValue();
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

            public Customer getCustomerByEmail (String email){
                List<Customer> customerList = controller.getData().getCustomerList();
                for (Customer customer : customerList) {
                    if (customer.getEmail().equalsIgnoreCase(email)) {
                        return customer;
                    }
                }
                return null;
            }

            public Item getItemByCode (String code){
                List<Item> itemList = controller.getData().getItemList();
                for (Item item : itemList) {
                    if (item.getCode().equalsIgnoreCase(code)) {
                        return item;
                    }
                }
                return null;
            }


            public void onClickSwitchCustomerScene (ActionEvent event) throws IOException {
                switchScene(event, "/view/customer-menu.fxml");

            }

            @FXML
            public void onClickListCustomerButton (ActionEvent actionEvent) throws IOException {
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

    public void onClickListStdCustomerButton (ActionEvent actionEvent) throws IOException {
        List<Customer> customerList = controller.getData().getCustomerList();

        List<String> customerStringList = new ArrayList<>();
        for (Customer customer : customerList) {
            if(customer.customerType().equals("S")) {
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

    public void onClickListPremiumCustomerButton (ActionEvent actionEvent) throws IOException {
        List<Customer> customerList = controller.getData().getCustomerList();

        List<String> customerStringList = new ArrayList<>();
        for (Customer customer : customerList) {
            if(customer.customerType().equals("P")) {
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

            public void addCustomer (ActionEvent event){

            }

            public void showCustomers (ActionEvent event){


            }


            public void onClickGetPendingOrdersButton (ActionEvent event){
                List<Order> orderList = controller.getData().getOrdersList();
                List<String> orderStringList = new ArrayList<>();

                for (Order order : orderList) {
                    if (!order.orderIsSent()) {
                        orderStringList.add(order.toString());
                    }
                }
                ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderStringList));

                StackPane root = new StackPane();
                root.getChildren().add(listView);
                Scene scene = new Scene(root, 640, 480);
                Stage stage = new Stage();
                stage.setTitle(" Lista de pedidos pendientes ");
                stage.setScene(scene);
                stage.show();
            }

            public void onClickGetSentOrdersButton (ActionEvent event){
                List<Order> orderList = controller.getData().getOrdersList();
                List<String> orderStringList = new ArrayList<>();

                for (Order order : orderList) {
                    if (order.orderIsSent()) {
                        orderStringList.add(order.toString());
                    }
                }
                ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderStringList));

                StackPane root = new StackPane();
                root.getChildren().add(listView);
                Scene scene = new Scene(root, 640, 480);
                Stage stage = new Stage();
                stage.setTitle(" Lista de pedidos pendientes ");
                stage.setScene(scene);
                stage.show();
            }

            public void onClickListOrdersButton (ActionEvent event){
                List<Order> orderList = controller.getData().getOrdersList();
                List<String> orderStringList = new ArrayList<>();
                for (Order orders : orderList) {
                    orderStringList.add(orders.toString());
                }
                ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderStringList));
                StackPane root = new StackPane();
                root.getChildren().add(listView);
                Scene scene = new Scene(root, 640, 480);
                Stage stage = new Stage();
                stage.setTitle(" Lista de Pedidos ");
                stage.setScene(scene);
                stage.show();

            }

            public void switchListOrdersbyCustomerScene (ActionEvent event) throws IOException {
                switchScene(event, "/view/order-by-customer.fxml");
            }

            @FXML
            private VBox ordersContainer;

            @FXML
            private TextArea ordersTextArea;

            @FXML
            public void onClickListOrdersByCustomerButton (ActionEvent event){
                String email = code.getText();
                List<Order> orderList = controller.getData().getOrdersList();
                List<String> orderListToString = new ArrayList<>();

                for (Order order : orderList) {
                    if (order.getCustomer().getEmail().equalsIgnoreCase(email)) {
                        orderListToString.add(orderList.toString());
                    }
                }

                ListView<String> listView = new ListView<String>(FXCollections.observableArrayList(orderListToString));

                ordersContainer.getChildren().add(listView);
            }

            public void switchListPendingOrdersbyCustomerScene (ActionEvent event) throws IOException {
                switchScene(event, "/view/pending-orders-by-customer.fxml");
            }
            public void onClickListPendingOrdersByCustomerButton (ActionEvent event){
                String email = code.getText();
                //Customer customerEmail = getCustomerByEmail(email);
                List<Order> orderList = controller.getData().getOrdersList();
                StringBuilder orderStringBuilder = new StringBuilder();

                for (Order order : orderList) {
                    if (!order.orderIsSent() && order.getCustomer().getEmail().equalsIgnoreCase(email)) {
                        orderStringBuilder.append(order.toString()).append("\n");
                    }
                }
                ordersTextArea.setText(orderStringBuilder.toString());
            }

            public void switchListSentOrdersByCustomerScene (ActionEvent event) throws IOException {
                switchScene(event, "/view/sent-orders-by-customer.fxml");
            }

            public void onClickListSentOrdersByCustomerButton (ActionEvent event){
                String email = code.getText();
                //Customer customerEmail = getCustomerByEmail(email);
                List<Order> orderList = controller.getData().getOrdersList();
                StringBuilder orderStringBuilder = new StringBuilder();

                for (Order order : orderList) {
                    if (order.orderIsSent() && order.getCustomer().getEmail().equalsIgnoreCase(email)) {
                        orderStringBuilder.append(order.toString()).append("\n");
                    }
                }
                ordersTextArea.setText(orderStringBuilder.toString());
            }

            public void onClickComebackSceneOrders (ActionEvent event) throws IOException {
                switchScene(event, "/view/order-menu.fxml");

            }

            char askManagement () {
                String input;
                char validatedInput;

                System.out.println("¿Qué quiere gestionar?");
                System.out.println("1. Artículo");
                System.out.println("2. Cliente");
                System.out.println("3. Pedido");
                System.out.println("0. Salir de la aplicación");

                input = keyboard.nextLine();

                ArrayList<Integer> availableActions = new ArrayList<>(Arrays.asList(0, 1, 2, 3));

                validatedInput = validateInput(input, availableActions);

                return validatedInput;
            }

            char askAction ( char selectedManagement){
                String input;
                char validatedInput;

                if (selectedManagement == '1') {
                    System.out.println("¿Qué acción quiere tomar?");
                    System.out.println("1. Añadir artículo");
                    System.out.println("2. Mostrar artículo");
                    System.out.println("0. Volver al menú");

                    input = keyboard.nextLine();

                    ArrayList<Integer> availableActions = new ArrayList<>(Arrays.asList(0, 1, 2));

                    validatedInput = validateInput(input, availableActions);

                    return validatedInput;
                } else if (selectedManagement == '2') {
                    System.out.println("¿Qué acción quiere tomar?");
                    System.out.println("1. Añadir cliente");
                    System.out.println("2. Mostrar todos los clientes");
                    System.out.println("3. Mostrar clientes estándar");
                    System.out.println("4. Mostrar clientes premium");
                    System.out.println("0. Volver al menú");

                    input = keyboard.nextLine();

                    ArrayList<Integer> availableActions = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4));

                    validatedInput = validateInput(input, availableActions);

                    return validatedInput;

                } else {
                    System.out.println("¿Qué acción quiere tomar?");
                    System.out.println("1. Añadir pedido");
                    System.out.println("2. Mostrar pedidos pendientes");
                    System.out.println("3. Mostrar pedidos enviados");
                    System.out.println("4. Eliminar pedido");
                    System.out.println("0. Volver al menú");

                    input = keyboard.nextLine();

                    ArrayList<Integer> availableActions = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4));

                    validatedInput = validateInput(input, availableActions);

                    return validatedInput;
                }
            }

            char validateInput (String input, ArrayList < Integer > availableActions){


                if (!availableActions.contains(Character.getNumericValue(input.charAt(0)))) {
                    System.out.println("Código incorrecto, vuelva a intentarlo");
                    return 'A';
                }
                return input.charAt(0);
            }

            String askField (String stringToPrint){

                System.out.println(stringToPrint);

                return keyboard.nextLine();
            }

            void addItemHandler () {
                try {
                    String code = askField("Introduzca código de artículo: ");
                    stringIsEmpty(code);
                    String description = askField("Introduzca descripción de artículo: ");
                    stringIsEmpty(description);
                    float price = Float.parseFloat((askField("Introduzca precio de artículo: ")));
                    float shippingCost = Float.parseFloat(askField("Introduzca precio de envío de artículo: "));
                    int prepTime = Integer.parseInt(askField("Introduzca tiempo de preparación de artículo: "));
                    //controller.getData().getItemsList().saveItem(code, description, price, shippingCost, prepTime);
                    controller.getData().saveItem(code, description, price, shippingCost, prepTime);

                } catch (ValueIsEmptyException e) {
                    System.out.println(e.getMessage());
                    addItemHandler();
                } catch (IllegalArgumentException e) {
                    System.out.println("Ha introducido un valor incorrecto, vuelva a intentarlo");
                    addItemHandler();
                }
            }

            void addCustomerHandler (String emailInput){
                try {
                    String name = askField("Introduzca nombre del cliente: ");
                    stringIsEmpty(name);
                    String address = askField("Introduzca dirección del cliente: ");
                    stringIsEmpty(address);
                    String nif = askField("Introduzca nif del cliente: ");
                    stringIsEmpty(nif);
                    String email;
//            String email = askField("Introduzca email del cliente: ");
//            System.out.println(email);
//            stringIsEmpty(email);
                    if (emailInput == null) {
                        email = askField("Introduzca email del cliente: ");
                    } else {
                        email = emailInput;
                    }

                    int isPremium = Integer.parseInt(askField("Presione 2 si se trata de un cliente premium, 1 si es standard: "));

                    if (isPremium == 2) {
                        controller.getData().saveCustomer(name, address, nif, email, true);

                    } else {
                        controller.getData().saveCustomer(name, address, nif, email, false);
                    }
                } catch (ValueIsEmptyException e) {
                    System.out.println(e.getMessage());
                    addCustomerHandler(emailInput);
                }
            }
            public void stringIsEmpty (String nameInput) throws ValueIsEmptyException {
                if (nameInput.isEmpty()) {
                    throw new ValueIsEmptyException("El campo no puede estar vacío, vuelva a intentarlo");
                }
            }

            void addOrderHandler () {
                try {
                    // Pedir información para el pedido
                    String email = askField("Introduzca el email del cliente relacionado al pedido: ");
                    stringIsEmpty(email);
                    Customer customer = controller.getData().getCustomerByEmail(email);

                    if (customer == null) {
                        System.out.println("No se ha encontrado ningún cliente con este e-mail, desea crearlo?");
                        int reuseEmail = Integer.parseInt(askField("Presione 1 si quiere crearlo, 0 si desa volver al menú: "));
                        if (reuseEmail == 0) {
                            return;
                        }
                        addCustomerHandler(email);
                        customer = controller.getData().getCustomerByEmail(email);
                    }

                    String itemCode = askField("Introduzca el código del artículo relacionado al pedido: ");
                    stringIsEmpty(itemCode);
                    Item item = controller.getData().getItemByCode(itemCode);

                    while (item == null) {
                        int returnVar = Integer.parseInt(askField("Presione 1 si quiere volver a introducir un código, 0 si desa volver al menú: "));
                        if (returnVar == 0) {
                            return;
                        }
                        itemCode = askField("Código de artículo incorrecto, vuelva a intentarlo ");
                        item = controller.getData().getItemByCode(itemCode);
                    }

                    int quantity = Integer.parseInt(askField("Introduzca la cantidad de artículos del pedido: "));

                    controller.getData().saveOrder(customer, item, quantity);

                } catch (ValueIsEmptyException | NumberFormatException e) {
                    System.out.println(e.getMessage());
                    addOrderHandler();
                } catch (IllegalArgumentException e) {
                    System.out.println("Ha introducido un valor incorrecto, vuelva a intentarlo");
                    addOrderHandler();
                } catch (DuplicateOrderIdException e) {
                    throw new RuntimeException(e);
                }
            }

            void deleteOrderHandler () {
                String id = askField("Introduzca número de identificación del pedido a eliminar: ");
                boolean orderIsSent = controller.getData().orderIsSent(id);
                if (orderIsSent) {
                    System.out.println("El pedido ya ha sido enviado y no puede eliminarse");
                } else {
                    controller.getData().deleteOrder(id);
                }
            }

            List<Order> showPendingOrdersHandler () {
                String input;
                List<Order> pendingOrders = new ArrayList<>();

                System.out.println("Introduzca el correo del cliente para mostrar sus pedidos pendientes o 0 para mostrarlos todos");
                input = keyboard.nextLine();

                if (Objects.equals(input, "0")) {
                    pendingOrders = controller.getData().getPendingOrdersList();
                } else {
                    Customer customer = controller.getData().getCustomerByEmail(input);
                    pendingOrders = controller.getData().getPendingOrdersByCustomerList(customer);
                }
                return pendingOrders;
            }

            List<Order> showSentOrdersHandler () {
                String input;
                List<Order> sentOrders = new ArrayList<>();

                System.out.println("Introduzca el correo del cliente para mostrar sus pedidos enviados o 0 para mostrarlos todos");
                input = keyboard.nextLine();

                if (Objects.equals(input, "0")) {
                    sentOrders = controller.getData().getSentOrdersList();
                } else {
                    Customer customer = controller.getData().getCustomerByEmail(input);
                    System.out.println(customer);
                    sentOrders = controller.getData().getSentOrdersByCustomerList(customer);
                }
                return sentOrders;
            }
        }



