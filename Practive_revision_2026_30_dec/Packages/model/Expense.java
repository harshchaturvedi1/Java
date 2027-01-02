package model;

public class Expense {
    private String category;
    private double amount;

    public Expense(String category, double amount){
        this.amount = amount;
        this.category = category;
    }

    public double getAmount(){
        return this.amount;
    }

    public String getCategory(){
        return this.category;
    }

    @Override
    public String toString() {
        String str = Double.toString(this.amount);
        return this.category + ": " + str;
    }

}