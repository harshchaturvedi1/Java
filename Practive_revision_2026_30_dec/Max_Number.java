public class Max_Number{

    public static int findLargest(int[] numbers) {
        // write your code here
        int max = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            max = (numbers[i] > max) ? numbers[i] : max;
        }
        return max;
    }

    public static void main(String[] args){
        // Question: write a Java method that takes an array of whole numbers and returns the largest one.
        System.out.println(findLargest(new int[]{3, 9, 2}));     // 9
        System.out.println(findLargest(new int[]{-5, -2, -8}));  // -2
        System.out.println(findLargest(new int[]{7}));           // 7
    }

/*

Correct. It gives 9, -2 and 7, and you avoided the common trap of starting with max = 0, which breaks on all-negative arrays.

What could be better
- Empty array: yours silently returns -2147483648, 
- which looks like a real answer. Starting with max = numbers[0] fails loudly instead. 
- We assumed no empty arrays, so it's not a bug here, but an interviewer will ask.


Ternary: it reassigns max on every loop, even when nothing changes. 
- A plain if is clearer:

    for (int number : numbers) {
        if (number > max) {
            max = number;
        }
    }

*/