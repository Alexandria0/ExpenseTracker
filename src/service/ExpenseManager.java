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

}
