public class Demo {
    public static void main(String[] args) {
        // ------ variables  -----------
        short x = 3; // 2 bytes
        int a = 345646; // 4 bytes
        long b = 234; // 8 bytes
        System.out.println("short type => " + x); // same for all

        double d = 23.45; // 8 bytes
        float e = 23.45f;  // 4 bytes

        char c = 'a';

        // ------ arithmetic  -----------
        long add = x + a + b ;
        System.out.println("addition => " + add);

        double add2 = x + a + b + d + e;

        // substraction 
        // division
        // multiplication
        // modulo / reminder


        // ------ relational  -----------
        //  < , > , = , == , !=

       // ------ logical  -----------
       // AND , OR , NOT => && , || , !
       // ternary operator
       // a = (x>10) ? 3 : 5;

       // --------------- switch statements ----------------
       /* switch (condition){
                case val1:
                    code block ;
                    break;
                default:
                    code block;
                    break;    
            }
       */
         

    }
}