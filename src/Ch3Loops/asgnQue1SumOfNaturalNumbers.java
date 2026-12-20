package Ch3Loops;

import java.util.Scanner;

public class asgnQue1SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Q.1. Write a Java program to calculate the sum of natural numbers up to a given positive integer 'n'.
        int sum = 0;
        System.out.print("Enter a number upto which you want to calculate sum: ");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            sum += i;
        }
        System.out.println("The sum of first "+n+" numbers is "+sum+".");

    }
}
