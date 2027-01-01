import java.util.*;

interface ExpenseService{
    void add(Expense expense);
    double getTotal();
}

class Expense {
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

class ExpenseServiceImpl implements ExpenseService {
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


public class Demo_oops {
    
    public static void main (String[] args){
        Expense exp1 = new Expense("cook", 5000.05);
        Expense exp2 = new Expense("maid", 2000.00);
        Expense exp3 = new Expense("food", 30500.00);

        ExpenseService expSer = new ExpenseServiceImpl();
        expSer.add(exp1);
        expSer.add(exp2);
        expSer.add(exp3);

        System.out.println("exp1 amount => " + exp1.getAmount());
        System.out.println("exp2 amount => " + exp2.getAmount());
        System.out.println("exp3 amount => " + exp3.getAmount());

        System.out.println(exp1.toString());

        System.out.println(expSer.getTotal());


    }
}

