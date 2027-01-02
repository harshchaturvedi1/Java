package app;

import model.Expense;
import service.ExpenseService;
import service.ExpenseServiceImpl;

public class Demo {
    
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