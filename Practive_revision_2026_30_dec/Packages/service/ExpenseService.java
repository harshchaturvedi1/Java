package service;
import model.Expense;

public interface ExpenseService{
    void add(Expense expense);
    double getTotal();
}
