package foodbank.ui;

import foodbank.dao.FoodItemDAO;
import foodbank.model.FoodItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

/**
 * UI Screen for managing Food Items
 */
public class FoodItemScreen {
    private VBox view;
    private TableView<FoodItem> table;
    private TextField itemNameField;
    private TextField quantityField;
    private TextField stockLevelField;
    private DatePicker expiryDatePicker;
    private DatePicker donationDatePicker;
    private TextField donorIdField;
    
    public FoodItemScreen() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        // Title
        Label title = new Label("Food Items Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        // Form for adding food items
        VBox formBox = createFormBox();
        
        // Table for displaying food items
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
        
        Label formTitle = new Label("Add/Update Food Item");
        formTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        HBox row1 = new HBox(10);
        itemNameField = new TextField();
        itemNameField.setPromptText("Item Name");
        itemNameField.setPrefWidth(150);
        
        quantityField = new TextField();
        quantityField.setPromptText("Quantity");
        quantityField.setPrefWidth(150);
        
        stockLevelField = new TextField();
        stockLevelField.setPromptText("Stock Level");
        stockLevelField.setPrefWidth(150);
        
        row1.getChildren().addAll(
            new Label("Item Name:"), itemNameField,
            new Label("Quantity:"), quantityField,
            new Label("Stock Level:"), stockLevelField
        );
        
        HBox row2 = new HBox(10);
        expiryDatePicker = new DatePicker();
        expiryDatePicker.setPrefWidth(150);
        expiryDatePicker.setPromptText("Expiry Date");
        
        donationDatePicker = new DatePicker();
        donationDatePicker.setPrefWidth(150);
        donationDatePicker.setPromptText("Donation Date");
        
        donorIdField = new TextField();
        donorIdField.setPromptText("Donor ID");
        donorIdField.setPrefWidth(150);
        
        row2.getChildren().addAll(
            new Label("Expiry Date:"), expiryDatePicker,
            new Label("Donation Date:"), donationDatePicker,
            new Label("Donor ID:"), donorIdField
        );
        
        HBox buttonBox = new HBox(10);
        Button addBtn = new Button("Add Item");
        addBtn.setPrefWidth(100);
        addBtn.setOnAction(e -> addFoodIteKOm());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setPrefWidth(100);
        clearBtn.setOnAction(e -> clearForm());
        
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setPrefWidth(150);
        deleteBtn.setOnAction(e -> deleteSelectedItem());
        
        buttonBox.getChildren().addAll(addBtn, clearBtn, deleteBtn);
        
        formBox.getChildren().addAll(formTitle, row1, row2, buttonBox);
        return formBox;
    }
    
    private TableView<FoodItem> createTable() {
        TableView<FoodItem> tableView = new TableView<>();
        
        TableColumn<FoodItem, Integer> itemIdCol = new TableColumn<>("Item ID");
        itemIdCol.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        itemIdCol.setPrefWidth(80);
        
        TableColumn<FoodItem, String> itemNameCol = new TableColumn<>("Item Name");
        itemNameCol.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        itemNameCol.setPrefWidth(150);
        
        TableColumn<FoodItem, Integer> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityCol.setPrefWidth(100);
        
        TableColumn<FoodItem, Integer> stockCol = new TableColumn<>("Stock Level");
        stockCol.setCellValueFactory(new PropertyValueFactory<>("stockLevel"));
        stockCol.setPrefWidth(100);
        
        TableColumn<FoodItem, LocalDate> expiryCol = new TableColumn<>("Expiry Date");
        expiryCol.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));
        expiryCol.setPrefWidth(120);
        
        TableColumn<FoodItem, LocalDate> donationCol = new TableColumn<>("Donation Date");
        donationCol.setCellValueFactory(new PropertyValueFactory<>("donationDate"));
        donationCol.setPrefWidth(120);
        
        TableColumn<FoodItem, Integer> donorIdCol = new TableColumn<>("Donor ID");
        donorIdCol.setCellValueFactory(new PropertyValueFactory<>("donorId"));
        donorIdCol.setPrefWidth(80);
        
        tableView.getColumns().addAll(itemIdCol, itemNameCol, quantityCol, stockCol, expiryCol, donationCol, donorIdCol);
        return tableView;
    }
    
    private void addFoodItem() {
        try {
            if (itemNameField.getText().isEmpty() || quantityField.getText().isEmpty() || 
                expiryDatePicker.getValue() == null || donationDatePicker.getValue() == null || 
                donorIdField.getText().isEmpty()) {
                showAlert("Please fill all fields", Alert.AlertType.WARNING);
                return;
            }
            
            LocalDate expiryDate = expiryDatePicker.getValue();
            LocalDate donationDate = donationDatePicker.getValue();
            LocalDate today = LocalDate.now();
            
            // Validate: Expiry date cannot be before today
            if (expiryDate.isBefore(today)) {
                showAlert("❌ Cannot Add Expired Item!\n\nExpiry Date: " + expiryDate + "\nToday's Date: " + today + 
                    "\n\nFood item has already expired. Please donate items that are still valid.", 
                    Alert.AlertType.ERROR);
                return;
            }
            
            // Validate: Donation date cannot be after expiry date
            if (donationDate.isAfter(expiryDate)) {
                showAlert("❌ Invalid Dates!\n\nDonation Date cannot be after Expiry Date.\n\nDonation Date: " + donationDate + 
                    "\nExpiry Date: " + expiryDate + "\n\nItem must be donated before it expires!", Alert.AlertType.ERROR);
                return;
            }
            
            // Warning: If expiry date is within 7 days
            if (expiryDate.isBefore(today.plusDays(8)) && expiryDate.isAfter(today)) {
                Alert warningAlert = new Alert(Alert.AlertType.WARNING);
                warningAlert.setTitle("⚠️ Expiry Warning");
                warningAlert.setHeaderText("Item expiring soon!");
                warningAlert.setContentText("This item will expire on " + expiryDate + 
                    " (in " + java.time.temporal.ChronoUnit.DAYS.between(today, expiryDate) + " days).\n\nDo you want to continue?");
                
                ButtonType yesButton = new ButtonType("Yes, Add");
                ButtonType noButton = new ButtonType("No, Cancel");
                warningAlert.getButtonTypes().setAll(yesButton, noButton);
                
                if (warningAlert.showAndWait().orElse(noButton) != yesButton) {
                    return;
                }
            }
            
            FoodItem item = new FoodItem(
                itemNameField.getText(),
                Integer.parseInt(quantityField.getText()),
                expiryDate,
                Integer.parseInt(stockLevelField.getText()),
                donationDate,
                Integer.parseInt(donorIdField.getText())
            );
            
            if (FoodItemDAO.addFoodItem(item)) {
                showAlert("✅ Food item added successfully!", Alert.AlertType.INFORMATION);
                clearForm();
                refreshTable();
            } else {
                showAlert("Failed to add food item", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid input format", Alert.AlertType.ERROR);
        }
    }
    
    private void deleteSelectedItem() {
        FoodItem selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (FoodItemDAO.deleteFoodItem(selected.getItemId())) {
                showAlert("Food item deleted successfully!", Alert.AlertType.INFORMATION);
                refreshTable();
            } else {
                showAlert("Failed to delete food item", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Please select an item to delete", Alert.AlertType.WARNING);
        }
    }
    
    private void clearForm() {
        itemNameField.clear();
        quantityField.clear();
        stockLevelField.clear();
        expiryDatePicker.setValue(null);
        donationDatePicker.setValue(null);
        donorIdField.clear();
    }
    
    public void refreshTable() {
        List<FoodItem> items = FoodItemDAO.getAllFoodItems();
        ObservableList<FoodItem> data = FXCollections.observableArrayList(items);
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
