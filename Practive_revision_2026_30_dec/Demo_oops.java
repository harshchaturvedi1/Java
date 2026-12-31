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


public class Demo_oops {
    
    public static void main (String[] args){
        Expense exp1 = new Expense("cook", 5000.05);
        Expense exp2 = new Expense("maid", 2000.00);
        Expense exp3 = new Expense("food", 30500.00);

        System.out.println("exp1 amount => " + exp1.getAmount());
        System.out.println("exp2 amount => " + exp2.getAmount());
        System.out.println("exp3 amount => " + exp3.getAmount());

        System.out.println(exp1.toString());


    }
}

