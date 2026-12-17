package model;

public class Expense {

    private final int id;
    private String description;
    private double amount;
    private String category;
    private static int totalExpenses = 0;

    public Expense(int id, String description, double amount, String category){
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        totalExpenses++;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }
    public static int getTotalExpenses(){
        return totalExpenses;
    }
    @Override
    public String toString(){
        return id + " " + description + " " + amount + " " + category;
    }
}