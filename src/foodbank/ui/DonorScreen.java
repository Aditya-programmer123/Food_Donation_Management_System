package foodbank.ui;

import foodbank.dao.DonorDAO;
import foodbank.model.Donor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

/**
 * UI Screen for managing Donors
 */
public class DonorScreen {
    private VBox view;
    private TableView<Donor> table;
    private TextField nameField;
    private TextField contactField;
    private TextField govIdField;
    private TextField addressField;
    private TextField managerIdField;
    
    public DonorScreen() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        // Title
        Label title = new Label("Donors Management");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        // Form for adding donors
        VBox formBox = createFormBox();
        
        // Table for displaying donors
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
        
        Label formTitle = new Label("Add/Update Donor");
        formTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        HBox row1 = new HBox(10);
        nameField = new TextField();
        nameField.setPromptText("Donor Name");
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
        addressField.setPrefWidth(150);
        
        managerIdField = new TextField();
        managerIdField.setPromptText("Manager ID");
        managerIdField.setPrefWidth(150);
        
        row2.getChildren().addAll(
            new Label("Address:"), addressField,
            new Label("Manager ID:"), managerIdField
        );
        
        HBox buttonBox = new HBox(10);
        Button addBtn = new Button("Add Donor");
        addBtn.setPrefWidth(100);
        addBtn.setOnAction(e -> addDonor());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setPrefWidth(100);
        clearBtn.setOnAction(e -> clearForm());
        
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setPrefWidth(150);
        deleteBtn.setOnAction(e -> deleteSelectedDonor());
        
        buttonBox.getChildren().addAll(addBtn, clearBtn, deleteBtn);
        
        formBox.getChildren().addAll(formTitle, row1, row2, buttonBox);
        return formBox;
    }
    
    private TableView<Donor> createTable() {
        TableView<Donor> tableView = new TableView<>();
        
        TableColumn<Donor, Integer> donorIdCol = new TableColumn<>("Donor ID");
        donorIdCol.setCellValueFactory(new PropertyValueFactory<>("donorId"));
        donorIdCol.setPrefWidth(80);
        
        TableColumn<Donor, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);
        
        TableColumn<Donor, String> contactCol = new TableColumn<>("Contact");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contact"));
        contactCol.setPrefWidth(120);
        
        TableColumn<Donor, String> govIdCol = new TableColumn<>("Government ID");
        govIdCol.setCellValueFactory(new PropertyValueFactory<>("govId"));
        govIdCol.setPrefWidth(120);
        
        TableColumn<Donor, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressCol.setPrefWidth(200);
        
        TableColumn<Donor, Integer> managerIdCol = new TableColumn<>("Manager ID");
        managerIdCol.setCellValueFactory(new PropertyValueFactory<>("managerId"));
        managerIdCol.setPrefWidth(100);
        
        tableView.getColumns().addAll(donorIdCol, nameCol, contactCol, govIdCol, addressCol, managerIdCol);
        return tableView;
    }
    
    private void addDonor() {
        try {
            if (nameField.getText().isEmpty() || contactField.getText().isEmpty() || 
                managerIdField.getText().isEmpty()) {
                showAlert("Please fill required fields", Alert.AlertType.WARNING);
                return;
            }
            
            Donor donor = new Donor(
                nameField.getText(),
                contactField.getText(),
                govIdField.getText(),
                addressField.getText(),
                Integer.parseInt(managerIdField.getText())
            );
            
            if (DonorDAO.addDonor(donor)) {
                showAlert("Donor added successfully!", Alert.AlertType.INFORMATION);
                clearForm();
                refreshTable();
            } else {
                showAlert("Failed to add donor", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid input format", Alert.AlertType.ERROR);
        }
    }
    
    private void deleteSelectedDonor() {
        Donor selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (DonorDAO.deleteDonor(selected.getDonorId())) {
                showAlert("Donor deleted successfully!", Alert.AlertType.INFORMATION);
                refreshTable();
            } else {
                showAlert("Failed to delete donor", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Please select a donor to delete", Alert.AlertType.WARNING);
        }
    }
    
    private void clearForm() {
        nameField.clear();
        contactField.clear();
        govIdField.clear();
        addressField.clear();
        managerIdField.clear();
    }
    
    public void refreshTable() {
        List<Donor> donors = DonorDAO.getAllDonors();
        ObservableList<Donor> data = FXCollections.observableArrayList(donors);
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
