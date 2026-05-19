package com.cointrack;

import java.time.LocalDate;
import java.util.UUID;

public class Expense {
    private String id;
    private String name;
    private double amount;
    private ExpenseCategory category;
    private LocalDate date;

    public Expense(String name, double amount, ExpenseCategory category, LocalDate date) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }


    public String getId() {
        return id;
    }


    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }













}
