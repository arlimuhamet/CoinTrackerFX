package com.cointrack;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PortfolioController {

    @FXML private TextField searchField;
    @FXML private ComboBox<String> filterComboBox;
    @FXML private TableView<Coin> portfolioTable;
    @FXML private TableColumn<Coin, String> coinColumn;
    @FXML private TableColumn<Coin, String> symbolColumn;
    @FXML private TableColumn<Coin, String> quantityColumn;
    @FXML private TableColumn<Coin, String> currentPriceColumn;
    @FXML private TableColumn<Coin, String> avgBuyColumn;
    @FXML private TableColumn<Coin, String> valueColumn;
    @FXML private TableColumn<Coin, String> pnlColumn;

    private Portfolio portfolio = AppState.getPortfolio();

    @FXML
    public void initialize() {
        portfolioTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        // Set up filter options
        filterComboBox.setItems(FXCollections.observableArrayList(
                "All", "Profitable", "In Loss"
        ));
        filterComboBox.setValue("All");
        filterComboBox.setOnAction(e -> refreshTable());

        // Search listener
        searchField.textProperty().addListener((obs, old, val) -> refreshTable());

        // Wire up columns
        coinColumn.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getName()));
        symbolColumn.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getSymbol()));
        quantityColumn.setCellValueFactory(d ->
                new SimpleStringProperty(
                        String.format("%.4f", d.getValue().getTotalQuantity())));
        currentPriceColumn.setCellValueFactory(d ->
                new SimpleStringProperty(
                        "$" + String.format("%.2f", d.getValue().getCurrentPrice())));
        avgBuyColumn.setCellValueFactory(d ->
                new SimpleStringProperty(
                        "$" + String.format("%.2f", d.getValue().getAverageBuyPrice())));
        valueColumn.setCellValueFactory(d ->
                new SimpleStringProperty(
                        "$" + String.format("%.2f",
                                d.getValue().getCurrentPrice() * d.getValue().getTotalQuantity())));
        pnlColumn.setCellValueFactory(d ->
                new SimpleStringProperty(
                        "$" + String.format("%.2f", d.getValue().getProfitLoss())));

        // Color P&L green/red
        pnlColumn.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    setStyle(item.startsWith("-")
                            ? "-fx-text-fill: red;"
                            : "-fx-text-fill: green;");
                }
            }
        });

        // Click row to go to Coin Detail
        portfolioTable.setOnMouseClicked(e -> {
            Coin selected = portfolioTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AppState.setSelectedCoin(selected);
                SceneManager.switchTo("coindetail.fxml");
            }
        });

        refreshTable();
    }

    private void refreshTable() {
        String search = searchField.getText().toLowerCase();
        String filter = filterComboBox.getValue();

        ObservableList<Coin> filtered = FXCollections.observableArrayList();

        for (Coin coin : portfolio.getAllCoins()) {
            boolean matchesSearch = coin.getName().toLowerCase().contains(search)
                    || coin.getSymbol().toLowerCase().contains(search);

            boolean matchesFilter = switch (filter) {
                case "Profitable" -> coin.getProfitLoss() > 0;
                case "In Loss"    -> coin.getProfitLoss() < 0;
                default           -> true;
            };

            if (matchesSearch && matchesFilter) {
                filtered.add(coin);
            }
        }

        portfolioTable.setItems(filtered);
    }

    @FXML public void onRefresh() { refreshTable(); }

    @FXML public void onDashboardClick()    { SceneManager.switchTo("dashboard.fxml"); }
    @FXML public void onPortfolioClick()    { SceneManager.switchTo("portfolio.fxml"); }
    @FXML public void onTransactionsClick() { SceneManager.switchTo("transactions.fxml"); }
    @FXML public void onHistoryClick()      { SceneManager.switchTo("history.fxml"); }
    @FXML public void onCoinDetailClick()   { SceneManager.switchTo("coindetail.fxml"); }
    @FXML public void onExpensesClick()     { SceneManager.switchTo("expenses.fxml"); }
    @FXML public void onSettingsClick()     { SceneManager.switchTo("settings.fxml"); }
}