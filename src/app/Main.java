package app;

import model.Expense;
import service.ExpenseManager;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Expense expense1 = new Expense(1, "descriere1", 7.9, "FOOD");
        Expense expense2 = new Expense(1, "descriere2", 8.9, "FOOD");
        Expense expense3 = new Expense(1, "descriere3", 9.92, "FOOD");

        ExpenseManager manager = new ExpenseManager();
        manager.addExpense(expense1);
        manager.addExpense(expense2);
        manager.addExpense(expense3);

        manager.displayExpenses();
        System.out.println("Suma cheltuielilor este: " + manager.calculateTotal());
        ExpenseManager.Statistics statistics = new ExpenseManager.Statistics();
        statistics.displayExpenseCount();
    }
}