package com.cointrack;

public class AppState {
    private static Portfolio portfolio = new Portfolio();
    private static ExpenseManager expenseManager  = new ExpenseManager();
    private static Currency selectedCurrency = Currency.USD;
    private static Coin selectedCoin = null;

    public static Portfolio getPortfolio() { return portfolio; }

    public static ExpenseManager getExpenseManager() { return expenseManager; }

    public static Currency getSelectedCurrency() { return selectedCurrency; }
    public static void setSelectedCurrency(Currency currency) { selectedCurrency = currency; }

    public static Coin getSelectedCoin() { return selectedCoin; }
    public static void setSelectedCoin(Coin coin) { selectedCoin = coin; }

















}
