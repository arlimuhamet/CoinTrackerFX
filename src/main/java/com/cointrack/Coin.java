package com.cointrack;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Coin {

        private String id;
        private String name;
        private String symbol;
        private double currentPrice;
        private List<Transaction> transactions;


    public Coin (String id, String name, String symbol){
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.transactions = new ArrayList<>();
    }


    public void buy(double quantity, double price) {
        transactions.add(new Transaction(TransactionType.BUY, quantity, price, LocalDate.now()));
    }


    public void sell(double quantity, double price) {
        if (quantity > getTotalQuantity()) {
            throw new IllegalArgumentException("Cannot sell more than you own");
        }
        transactions.add(new Transaction(TransactionType.SELL, quantity, price, LocalDate.now()));
    }

    //to get toral quantity of coins
    public double getTotalQuantity() {
        double total = 0;
        for (Transaction i : transactions) {
            if (i.type() == TransactionType.BUY) {
                total += i.quantity();
            }
            else if (i.type() == TransactionType.SELL) {
                total -= i.quantity();
            }

        }
    return total;
    }

    public double getAverageBuyPrice() {
        double totalBuy = 0;
        double price = 0;

        for (Transaction i : transactions) {
            if (i.type() == TransactionType.BUY) {
                price +=i.priceAtTime() ;
                totalBuy ++;
            }
        }
        return totalBuy == 0? 0: price/totalBuy;
    }


    public double getProfitLoss() {
        return (currentPrice - getAverageBuyPrice()) * getTotalQuantity();
    }


    public String getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getSymbol() {
        return symbol;
    }


    public double getCurrentPrice() {
        return currentPrice;
    }


    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setCurrentPrice(double currentPrice){
        this.currentPrice = currentPrice;

    }















    }





