package foodbank.ui;

import foodbank.dao.FoodItemDAO;
import foodbank.dao.BeneficiaryDAO;
import foodbank.model.FoodItem;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;

import java.time.LocalDate;
import java.util.List;

/**
 * Dashboard Screen showing overview and alerts
 */
public class DashboardScreen {
    private VBox view;
    
    public DashboardScreen() {
        createView();
    }
    
    private void createView() {
        view = new VBox(20);
        view.setPadding(new Insets(30));
        view.setStyle("-fx-background-color: #f5f5f5;");
        
        // Title
        Label title = new Label("Food Bank Dashboard");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Statistics
        GridPane statsGrid = createStatsGrid();
        
        // Alerts
        VBox alertsBox = createAlertsBox();
        
        view.getChildren().addAll(title, statsGrid, alertsBox);
    }
    
    private GridPane createStatsGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setPadding(new Insets(20));
        grid.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        // Total Food Items
        Label totalItemsLabel = new Label("Total Food Items");
        totalItemsLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label totalItemsCount = new Label(String.valueOf(FoodItemDAO.getAllFoodItems().size()));
        totalItemsCount.setStyle("-fx-font-size: 24px; -fx-text-fill: #27ae60;");
        
        // Low Stock Items
        Label lowStockLabel = new Label("Low Stock Items (< 10)");
        lowStockLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label lowStockCount = new Label(String.valueOf(FoodItemDAO.getLowStockItems(10).size()));
        lowStockCount.setStyle("-fx-font-size: 24px; -fx-text-fill: #e74c3c;");
        
        // Expiring Soon (7 days)
        Label expiringLabel = new Label("Expiring Soon (7 days)");
        expiringLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label expiringCount = new Label(String.valueOf(FoodItemDAO.getExpiringItems(7).size()));
        expiringCount.setStyle("-fx-font-size: 24px; -fx-text-fill: #f39c12;");
        
        // Total Beneficiaries
        Label totalBenefLabel = new Label("Total Beneficiaries");
        totalBenefLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label totalBenefCount = new Label(String.valueOf(BeneficiaryDAO.getAllBeneficiaries().size()));
        totalBenefCount.setStyle("-fx-font-size: 24px; -fx-text-fill: #3498db;");
        
        grid.add(totalItemsLabel, 0, 0);
        grid.add(totalItemsCount, 0, 1);
        
        grid.add(lowStockLabel, 1, 0);
        grid.add(lowStockCount, 1, 1);
        
        grid.add(expiringLabel, 2, 0);
        grid.add(expiringCount, 2, 1);
        
        grid.add(totalBenefLabel, 3, 0);
        grid.add(totalBenefCount, 3, 1);
        
        return grid;
    }
    
    private VBox createAlertsBox() {
        VBox alertsBox = new VBox(15);
        alertsBox.setPadding(new Insets(20));
        alertsBox.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label alertsTitle = new Label("System Alerts");
        alertsTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        List<FoodItem> lowStockItems = FoodItemDAO.getLowStockItems(10);
        List<FoodItem> expiringItems = FoodItemDAO.getExpiringItems(7);
        
        VBox lowStockBox = new VBox(5);
        lowStockBox.setStyle("-fx-border-color: #e74c3c; -fx-border-radius: 3; -fx-padding: 10;");
        Label lowStockTitle = new Label("⚠ Low Stock Alert:");
        lowStockTitle.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        
        if (lowStockItems.isEmpty()) {
            lowStockBox.getChildren().addAll(lowStockTitle, new Label("All items have sufficient stock"));
        } else {
            lowStockBox.getChildren().add(lowStockTitle);
            for (FoodItem item : lowStockItems) {
                Label alert = new Label("• " + item.getItemName() + " - Stock: " + item.getStockLevel());
                lowStockBox.getChildren().add(alert);
            }
        }
        
        VBox expiryBox = new VBox(5);
        expiryBox.setStyle("-fx-border-color: #f39c12; -fx-border-radius: 3; -fx-padding: 10;");
        Label expiryTitle = new Label("⚠ Expiry Alert:");
        expiryTitle.setStyle("-fx-text-fill: #f39c12; -fx-font-weight: bold;");
        
        if (expiringItems.isEmpty()) {
            expiryBox.getChildren().addAll(expiryTitle, new Label("No items expiring soon"));
        } else {
            expiryBox.getChildren().add(expiryTitle);
            for (FoodItem item : expiringItems) {
                Label alert = new Label("• " + item.getItemName() + " - Expires: " + item.getExpiryDate());
                expiryBox.getChildren().add(alert);
            }
        }
        
        alertsBox.getChildren().addAll(alertsTitle, lowStockBox, expiryBox);
        return alertsBox;
    }
    
    public VBox getView() {
        return view;
    }
}
