package service;
import model.Expense;
import java.util.*;

public class ExpenseServiceImpl implements ExpenseService {
    private List<Expense> expenses = new ArrayList<>();

    @Override
    public void add(Expense expense){
        this.expenses.add(expense);
    }

    @Override
    public double getTotal(){
        double total = 0;
        for (Expense exp: expenses) {
            total += exp.getAmount();
        }
        return total;
    }

}