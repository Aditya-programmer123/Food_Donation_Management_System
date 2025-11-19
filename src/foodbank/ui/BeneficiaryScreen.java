package foodbank.ui;

import foodbank.dao.BeneficiaryDAO;
import foodbank.dao.FoodItemDAO;
import foodbank.model.Beneficiary;
import foodbank.model.FoodItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

/**
 * UI Screen for managing Beneficiaries
 */
public class BeneficiaryScreen {
    private VBox view;
    private TableView<Beneficiary> table;
    private TextField nameField;
    private TextField contactField;
    private TextField govIdField;
    private TextField addressField;
    private TextField itemIdField;
    private TextField donationQtyField;
    private Label availableQtyLabel;
    private int currentAvailable = -1;
    
    public BeneficiaryScreen() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        // Title
        Label title = new Label("Beneficiaries Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        // Form for adding beneficiaries
        VBox formBox = createFormBox();
        
        // Table for displaying beneficiaries
        table = createTable();
        
        ScrollPane scrollPane = new ScrollPane(table);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(400);
        
        view.getChildren().addAll(title, formBox, new Separator(), scrollPane);
        refreshTable();
    }
    
    private VBox createFormBox() {
        VBox formBox = new VBox(10);
        formBox.setPadding(new Insets(15));
        formBox.setStyle("-fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label formTitle = new Label("Add/Update Beneficiary");
        formTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        HBox row1 = new HBox(10);
        nameField = new TextField();
        nameField.setPromptText("Beneficiary Name");
        nameField.setPrefWidth(150);
        
        contactField = new TextField();
        contactField.setPromptText("Contact");
        contactField.setPrefWidth(150);
        
        govIdField = new TextField();
        govIdField.setPromptText("Government ID");
        govIdField.setPrefWidth(150);
        
        row1.getChildren().addAll(
            new Label("Name:"), nameField,
            new Label("Contact:"), contactField,
            new Label("Gov ID:"), govIdField
        );
        
        HBox row2 = new HBox(10);
        addressField = new TextField();
        addressField.setPromptText("Address");
        addressField.setPrefWidth(200);
        
        row2.getChildren().addAll(
            new Label("Address:"), addressField
        );
        
        HBox row3 = new HBox(10);
        itemIdField = new TextField();
        itemIdField.setPromptText("Item ID (Optional)");
        itemIdField.setPrefWidth(150);
        
        donationQtyField = new TextField();
        donationQtyField.setPromptText("Donate Quantity");
        donationQtyField.setPrefWidth(150);

        availableQtyLabel = new Label("Available: -");
        availableQtyLabel.setPrefWidth(150);

        Button checkAvailBtn = new Button("Check Availability");
        checkAvailBtn.setOnAction(e -> checkAvailability());
        checkAvailBtn.setPrefWidth(150);

        // When itemId text changes, reset availability until checked
        itemIdField.textProperty().addListener((obs, oldVal, newVal) -> {
            availableQtyLabel.setText("Available: -");
            currentAvailable = -1;
        });

        // When itemId field loses focus, auto-check availability
        itemIdField.focusedProperty().addListener((obs, oldVal, focused) -> {
            if (!focused) {
                checkAvailability();
            }
        });

        // Validate donation quantity as user types; clamp to available if known
        donationQtyField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.isEmpty()) return;
            try {
                int val = Integer.parseInt(newVal);
                if (val < 0) {
                    donationQtyField.setText("0");
                    return;
                }
                if (currentAvailable >= 0 && val > currentAvailable) {
                    // clamp the value to available and notify user once
                    donationQtyField.setText(String.valueOf(currentAvailable));
                }
            } catch (NumberFormatException ex) {
                // ignore non-integer while typing
            }
        });
        
        row3.getChildren().addAll(
            new Label("Item ID:"), itemIdField,
            new Label("Qty to Donate:"), donationQtyField,
            checkAvailBtn,
            availableQtyLabel
        );
        
        HBox buttonBox = new HBox(10);
        Button addBtn = new Button("Add Beneficiary");
        addBtn.setPrefWidth(130);
        addBtn.setOnAction(e -> addBeneficiary());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setPrefWidth(100);
        clearBtn.setOnAction(e -> clearForm());
        
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setPrefWidth(150);
        deleteBtn.setOnAction(e -> deleteSelectedBeneficiary());
        
        buttonBox.getChildren().addAll(addBtn, clearBtn, deleteBtn);
        
        formBox.getChildren().addAll(formTitle, row1, row2, buttonBox);
        return formBox;
    }
    
    private TableView<Beneficiary> createTable() {
        TableView<Beneficiary> tableView = new TableView<>();
        
        TableColumn<Beneficiary, Integer> benefIdCol = new TableColumn<>("Beneficiary ID");
        benefIdCol.setCellValueFactory(new PropertyValueFactory<>("beneficiaryId"));
        benefIdCol.setPrefWidth(100);
        
        TableColumn<Beneficiary, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);
        
        TableColumn<Beneficiary, String> contactCol = new TableColumn<>("Contact");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contact"));
        contactCol.setPrefWidth(120);
        
        TableColumn<Beneficiary, String> govIdCol = new TableColumn<>("Government ID");
        govIdCol.setCellValueFactory(new PropertyValueFactory<>("govId"));
        govIdCol.setPrefWidth(120);
        
        TableColumn<Beneficiary, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressCol.setPrefWidth(200);
        
        TableColumn<Beneficiary, Integer> itemIdCol = new TableColumn<>("Item ID");
        itemIdCol.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        itemIdCol.setPrefWidth(80);

        TableColumn<Beneficiary, Integer> donatedQtyCol = new TableColumn<>("Donated Qty");
        donatedQtyCol.setCellValueFactory(new PropertyValueFactory<>("donatedQuantity"));
        donatedQtyCol.setPrefWidth(100);
        
        tableView.getColumns().addAll(benefIdCol, nameCol, contactCol, govIdCol, addressCol, itemIdCol, donatedQtyCol);
        return tableView;
    }
    
    private void addBeneficiary() {
        try {
            if (nameField.getText().isEmpty() || contactField.getText().isEmpty()) {
                showAlert("Please fill required fields", Alert.AlertType.WARNING);
                return;
            }
            
            int itemId = 0;
            if (!itemIdField.getText().isEmpty()) {
                itemId = Integer.parseInt(itemIdField.getText());
            }
            // If an item is specified, validate donation quantity against available stock
            int donateQty = 0;
            if (itemId > 0) {
                // If donation quantity not entered, prompt the user with an input dialog
                if (donationQtyField.getText().isEmpty()) {
                    TextInputDialog qtyDialog = new TextInputDialog();
                    qtyDialog.setTitle("Enter Donation Quantity");
                    qtyDialog.setHeaderText("Please enter quantity to donate for Item ID: " + itemId);
                    qtyDialog.setContentText("Quantity:");
                    java.util.Optional<String> result = qtyDialog.showAndWait();
                    if (result.isPresent()) {
                        donationQtyField.setText(result.get());
                    } else {
                        // user cancelled
                        return;
                    }
                }

                donateQty = Integer.parseInt(donationQtyField.getText());

                FoodItem item = FoodItemDAO.getFoodItemById(itemId);
                if (item == null) {
                    showAlert("Selected item not found", Alert.AlertType.ERROR);
                    return;
                }

                // update known available amount
                currentAvailable = item.getQuantity();

                if (donateQty <= 0) {
                    showAlert("Donation quantity must be greater than zero", Alert.AlertType.WARNING);
                    return;
                }

                if (donateQty > item.getQuantity()) {
                    showAlert("Only " + item.getQuantity() + " unit(s) available. Please enter a smaller quantity.", Alert.AlertType.WARNING);
                    return;
                }
            }

            Beneficiary beneficiary = new Beneficiary(
                nameField.getText(),
                contactField.getText(),
                govIdField.getText(),
                addressField.getText(),
                itemId
            );

            // Use transactional DAO method to atomically decrement food quantity and insert beneficiary
            beneficiary.setDonatedQuantity(donateQty);
            boolean ok;
            if (itemId > 0 && donateQty > 0) {
                ok = BeneficiaryDAO.addBeneficiaryWithDonation(beneficiary, donateQty);
            } else {
                // No item/donation specified — regular add
                ok = BeneficiaryDAO.addBeneficiary(beneficiary);
            }

            if (ok) {
                showAlert("Beneficiary added successfully!", Alert.AlertType.INFORMATION);
                clearForm();
                refreshTable();
            } else {
                showAlert("Failed to add beneficiary or insufficient stock.", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid input format", Alert.AlertType.ERROR);
        }
    }

    private void checkAvailability() {
        try {
            if (itemIdField.getText().isEmpty()) {
                showAlert("Please enter an Item ID to check availability", Alert.AlertType.WARNING);
                return;
            }

            int itemId = Integer.parseInt(itemIdField.getText());
            FoodItem item = FoodItemDAO.getFoodItemById(itemId);
            if (item == null) {
                availableQtyLabel.setText("Available: -");
                showAlert("Item not found", Alert.AlertType.ERROR);
                return;
            }

            currentAvailable = item.getQuantity();
            availableQtyLabel.setText("Available: " + currentAvailable);
        } catch (NumberFormatException e) {
            showAlert("Invalid Item ID", Alert.AlertType.ERROR);
        }
    }
    
    private void deleteSelectedBeneficiary() {
        Beneficiary selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (BeneficiaryDAO.deleteBeneficiary(selected.getBeneficiaryId())) {
                showAlert("Beneficiary deleted successfully!", Alert.AlertType.INFORMATION);
                refreshTable();
            } else {
                showAlert("Failed to delete beneficiary", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Please select a beneficiary to delete", Alert.AlertType.WARNING);
        }
    }
    
    private void clearForm() {
        nameField.clear();
        contactField.clear();
        govIdField.clear();
        addressField.clear();
        itemIdField.clear();
        donationQtyField.clear();
        availableQtyLabel.setText("Available: -");
    }
    
    public void refreshTable() {
        List<Beneficiary> beneficiaries = BeneficiaryDAO.getAllBeneficiaries();
        ObservableList<Beneficiary> data = FXCollections.observableArrayList(beneficiaries);
        table.setItems(data);
    }
    
    private void showAlert(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("Information");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public VBox getView() {
        return view;
    }
}
