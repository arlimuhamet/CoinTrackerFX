package com.cointrack;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;

import java.util.List;
import java.util.Map;

public class DashboardController {

    @FXML private Label totalValueLabel;
    @FXML private Label profitLossLabel;
    @FXML private Label topGainerLabel;
    @FXML private Label topLoserLabel;
    @FXML private PieChart portfolioPieChart;

    private Portfolio portfolio = AppState.getPortfolio();

    @FXML
    public void initialize() {
        // Load sample data if portfolio is empty
        if (portfolio.getTotalCoins() == 0) {
            Coin btc = new Coin("bitcoin", "Bitcoin", "BTC");
            btc.buy(0.5, 60000);
            portfolio.addCoin(btc);

            Coin eth = new Coin("ethereum", "Ethereum", "ETH");
            eth.buy(2.0, 2500);
            portfolio.addCoin(eth);
        }

        // Show stale data immediately so screen isn't blank
        updateDashboard();

        // Fetch live prices in background so UI doesn't freeze
        fetchLivePrices();
    }

    private void fetchLivePrices() {
        Thread thread = new Thread(() -> {
            try {
                List<String> ids = portfolio.getAllCoins()
                        .stream()
                        .map(Coin::getId)
                        .toList();

                Map<String, Double> prices = CoinGeckoService.getPrices(ids);

                for (Coin coin : portfolio.getAllCoins()) {
                    Double price = prices.get(coin.getId());
                    if (price != null) coin.setCurrentPrice(price);
                }

                // Update UI back on the JavaFX thread
                Platform.runLater(this::updateDashboard);

            } catch (Exception e) {
                System.out.println("Price fetch error: " + e.getMessage());
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    private void updateDashboard() {
        // Metric cards
        totalValueLabel.setText("$" + String.format("%.2f", portfolio.getTotalValue()));

        double totalPnL = portfolio.getAllCoins()
                .stream()
                .mapToDouble(Coin::getProfitLoss)
                .sum();
        profitLossLabel.setText((totalPnL >= 0 ? "+$" : "-$") +
                String.format("%.2f", Math.abs(totalPnL)));

        portfolio.getAllCoins().stream()
                .max((a, b) -> Double.compare(a.getProfitLoss(), b.getProfitLoss()))
                .ifPresent(c -> topGainerLabel.setText(
                        c.getSymbol() + " +$" + String.format("%.2f", c.getProfitLoss())));

        portfolio.getAllCoins().stream()
                .min((a, b) -> Double.compare(a.getProfitLoss(), b.getProfitLoss()))
                .ifPresent(c -> topLoserLabel.setText(
                        c.getSymbol() + " -$" + String.format("%.2f", Math.abs(c.getProfitLoss()))));

        // Pie chart
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        for (Coin coin : portfolio.getAllCoins()) {
            double value = coin.getCurrentPrice() * coin.getTotalQuantity();
            if (value > 0) {
                pieData.add(new PieChart.Data(coin.getSymbol(), value));
            }
        }
        portfolioPieChart.setData(pieData);
        portfolioPieChart.setTitle("Portfolio Allocation");
    }

    @FXML public void onRefresh() { fetchLivePrices(); }

    @FXML public void onDashboardClick()    { SceneManager.switchTo("dashboard.fxml"); }
    @FXML public void onPortfolioClick()    { SceneManager.switchTo("portfolio.fxml"); }
    @FXML public void onTransactionsClick() { SceneManager.switchTo("transactions.fxml"); }
    @FXML public void onHistoryClick()      { SceneManager.switchTo("history.fxml"); }
    @FXML public void onCoinDetailClick()   { SceneManager.switchTo("coindetail.fxml"); }
    @FXML public void onExpensesClick()     { SceneManager.switchTo("expenses.fxml"); }
    @FXML public void onSettingsClick()     { SceneManager.switchTo("settings.fxml"); }
}