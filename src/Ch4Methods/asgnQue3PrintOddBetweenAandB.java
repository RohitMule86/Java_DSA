package Ch4Methods;

import java.util.Scanner;

public class asgnQue3PrintOddBetweenAandB {

    public static void printOddBetweenTwo(int n1, int n2) {
        for (int i = n1; i <= n2; i++) {
            if (i % 2 != 0) {  // Check if the number is odd
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        //Q.3. Given two numbers a and b, write a method to print all odd numbers between them.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();
        printOddBetweenTwo(n1,n2);
    }
}
