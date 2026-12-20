package Ch4Methods;

import java.util.Scanner;

public class asgnQue1SquareOfFirstNNaturalNumbers {

    public static int square(int n){
        int sum = 0;
        int sq = 1;
        for (int i = 1; i <= n; i++) {
            sq = i*i;
            sum = sum + sq;
            // sum += i * i; // Add square of the number insted use this
        }
        return sum;
    }

    public static void main(String[] args) {
        //Q.1. Write a method to print squares of the first n natural numbers, taking n as an argument to the method.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to print square of first n natural numbers: ");
        int n = sc.nextInt();
        int result = square(n);
        System.out.print("The sum of first natural number is "+result);
    }
}
