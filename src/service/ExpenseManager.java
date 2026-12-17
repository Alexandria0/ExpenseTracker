package service;

import model.Expense;
import java.util.ArrayList;

public class ExpenseManager {
    private ArrayList<Expense> expenses;

    public  ExpenseManager(){
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense){
        expenses.add(expense);
    }
    public void displayExpenses(){
        for(Expense expense : expenses){
            System.out.println(expense);
        }
    }
    public double calculateTotal(){
        double sum = 0;
        for(Expense expense : expenses){
            sum += expense.getAmount();
        }
        return sum;
    }
    public static class Statistics{
        public void displayTotal(double total){
            System.out.println("Total expenses: " + total);
        }

        public void displayExpenseCount() {
            System.out.println("Total number of expenses: " + Expense.getTotalExpenses());
        }
    }

}
