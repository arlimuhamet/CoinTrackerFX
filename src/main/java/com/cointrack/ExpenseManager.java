package com.cointrack;

import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {




    private List<Expense> expenses;



    public ExpenseManager() {
        this.expenses = new ArrayList<Expense>();
    }



    public void addExpense(Expense expense) {
        expenses.add(expense);
    }
    public List<Expense> getAllExpenses() {
        return expenses;
    }


    public List<Expense> getByCategory(ExpenseCategory category){
        List<Expense> result = new ArrayList<>();
        for(Expense expense : expenses){
            if(expense.getCategory().equals(category)){
                expenses.add(expense);
            }
        }
        return result;
    }

    public double getTotalByCategory(ExpenseCategory category){
        double total = 0;
        for(Expense expense : expenses){
            if(expense.getCategory().equals(category)){
                total += expense.getAmount();
            }
        }
        return total;
    }

    public double getMonthlyTotal(int month, int year){
        double total = 0;
        for(Expense expense : expenses){
            if(expense.getDate().getMonthValue() == month && expense.getDate().getYear() == year){
                total += expense.getAmount();
            }
        }
        return total;
    }

    public double getGrandTotal(){
        double total = 0;
        for(Expense expense : expenses){
            total += expense.getAmount();
        }
        return total;
    }
















}
