package com.cointrack;

import javafx.fxml.FXML;

public class SettingsController {
    @FXML
    public void initialize() {}
    @FXML
    public void onRefresh() {
        // Settings don't need refreshing, leave empty for now
    }

    @FXML
    public void onDashboardClick()    { SceneManager.switchTo("dashboard.fxml"); }
    @FXML public void onPortfolioClick()    { SceneManager.switchTo("portfolio.fxml"); }
    @FXML public void onTransactionsClick() { SceneManager.switchTo("transactions.fxml"); }
    @FXML public void onHistoryClick()      { SceneManager.switchTo("history.fxml"); }
    @FXML public void onCoinDetailClick()   { SceneManager.switchTo("coindetail.fxml"); }
    @FXML public void onExpensesClick()     { SceneManager.switchTo("expenses.fxml"); }
    @FXML public void onSettingsClick()     { SceneManager.switchTo("settings.fxml"); }
}
