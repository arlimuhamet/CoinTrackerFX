package com.cointrack;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TransactionsController {

    @FXML private ToggleButton buyToggle;
    @FXML private ToggleButton sellToggle;
    @FXML private TextField coinNameField;
    @FXML private TextField symbolField;
    @FXML private TextField quantityField;
    @FXML private TextField priceField;
    @FXML private Label totalCostLabel;
    @FXML private TableView<Transaction> recentActivityTable;
    @FXML private TableColumn<Transaction, String> typeColumn;
    @FXML private TableColumn<Transaction, String> coinColumn;
    @FXML private TableColumn<Transaction, String> totalColumn;

    private Portfolio portfolio = AppState.getPortfolio();
    private boolean isBuy = true;

    @FXML
    public void initialize() {
        // Toggle logic
        buyToggle.setSelected(true);
        buyToggle.setOnAction(e -> { isBuy = true;  sellToggle.setSelected(false); });
        sellToggle.setOnAction(e -> { isBuy = false; buyToggle.setSelected(false); });

        // Live total cost preview
        quantityField.textProperty().addListener((obs, old, val) -> updateTotal());
        priceField.textProperty().addListener((obs, old, val) -> updateTotal());

        // Table columns
        typeColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().type().toString()));

        coinColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().quantity() + " coins"));

        totalColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        "$" + String.format("%.2f",
                                data.getValue().quantity() * data.getValue().priceAtTime())));

        refreshTable();
    }

    private void updateTotal() {
        try {
            double qty   = Double.parseDouble(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());
            totalCostLabel.setText("$" + String.format("%.2f", qty * price));
        } catch (NumberFormatException e) {
            totalCostLabel.setText("$0.00");
        }
    }

    @FXML
    public void onSubmitTransaction() {
        String name   = coinNameField.getText().trim();
        String symbol = symbolField.getText().trim().toUpperCase();
        String qtyStr = quantityField.getText().trim();
        String priceStr = priceField.getText().trim();

        if (name.isEmpty() || symbol.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
            showAlert("Please fill in all fields.");
            return;
        }

        try {
            double quantity = Double.parseDouble(qtyStr);
            double price    = Double.parseDouble(priceStr);
            String id       = name.toLowerCase().replace(" ", "");

            if (!portfolio.hasCoin(id)) {
                portfolio.addCoin(new Coin(id, name, symbol));
            }

            Coin coin = portfolio.getCoin(id);

            if (isBuy) {
                coin.buy(quantity, price);
            } else {
                coin.sell(quantity, price);
            }

            clearForm();
            refreshTable();

        } catch (NumberFormatException e) {
            showAlert("Quantity and price must be valid numbers.");
        } catch (IllegalArgumentException e) {
            showAlert(e.getMessage());
        }
    }

    private void refreshTable() {
        ObservableList<Transaction> allTransactions = FXCollections.observableArrayList();
        for (Coin coin : portfolio.getAllCoins()) {
            allTransactions.addAll(coin.getTransactions());
        }
        recentActivityTable.setItems(allTransactions);
    }

    private void clearForm() {
        coinNameField.clear();
        symbolField.clear();
        quantityField.clear();
        priceField.clear();
        totalCostLabel.setText("$0.00");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Transaction Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML public void onDashboardClick()    { SceneManager.switchTo("dashboard.fxml"); }
    @FXML public void onPortfolioClick()    { SceneManager.switchTo("portfolio.fxml"); }
    @FXML public void onTransactionsClick() { SceneManager.switchTo("transactions.fxml"); }
    @FXML public void onHistoryClick()      { SceneManager.switchTo("history.fxml"); }
    @FXML public void onCoinDetailClick()   { SceneManager.switchTo("coindetail.fxml"); }
    @FXML public void onExpensesClick()     { SceneManager.switchTo("expenses.fxml"); }
    @FXML public void onSettingsClick()     { SceneManager.switchTo("settings.fxml"); }
}