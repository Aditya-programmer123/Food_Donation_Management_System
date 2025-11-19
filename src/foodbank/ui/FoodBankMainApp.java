package foodbank.ui;

import foodbank.config.DBConnection;
import foodbank.util.DatabaseInitializer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX Main Application for Food Bank Management System
 */
public class FoodBankMainApp extends Application {
    
    private BorderPane root;
    private Stage primaryStage;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        
        try {
            // Initialize database with sample data if needed
            DatabaseInitializer.initializeDatabase();
            
            // Test database connection
            DBConnection.testConnection();
            
            // Create root layout
            root = new BorderPane();
            
            // Top navigation bar
            HBox navBar = createNavigationBar();
            root.setTop(navBar);
            
            // Default screen - Dashboard
            root.setCenter(new DashboardScreen().getView());
            
            // Create scene and stage
            Scene scene = new Scene(root, 1000, 700);
            primaryStage.setTitle("Food Bank Management System");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (Exception e) {
            showError("Database Connection Error", e.getMessage());
            e.printStackTrace();
        }
    }
    
    private HBox createNavigationBar() {
        HBox navBar = new HBox(10);
        navBar.setPadding(new Insets(10));
        navBar.setStyle("-fx-background-color: #2c3e50; -fx-spacing: 5;");
        
        Button dashboardBtn = new Button("Dashboard");
        dashboardBtn.setStyle("-fx-font-size: 12; -fx-padding: 8px 20px;");
        dashboardBtn.setOnAction(e -> root.setCenter(new DashboardScreen().getView()));
        
        Button foodItemsBtn = new Button("Food Items");
        foodItemsBtn.setStyle("-fx-font-size: 12; -fx-padding: 8px 20px;");
        foodItemsBtn.setOnAction(e -> root.setCenter(new FoodItemScreen().getView()));
        
        Button donorsBtn = new Button("Donors");
        donorsBtn.setStyle("-fx-font-size: 12; -fx-padding: 8px 20px;");
        donorsBtn.setOnAction(e -> root.setCenter(new DonorScreen().getView()));
        
        Button beneficiariesBtn = new Button("Beneficiaries");
        beneficiariesBtn.setStyle("-fx-font-size: 12; -fx-padding: 8px 20px;");
        beneficiariesBtn.setOnAction(e -> root.setCenter(new BeneficiaryScreen().getView()));
        
        Button exitBtn = new Button("Exit");
        exitBtn.setStyle("-fx-font-size: 12; -fx-padding: 8px 20px;");
        exitBtn.setOnAction(e -> System.exit(0));
        
        navBar.getChildren().addAll(dashboardBtn, foodItemsBtn, donorsBtn, beneficiariesBtn, exitBtn);
        return navBar;
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
