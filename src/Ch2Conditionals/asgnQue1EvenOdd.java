package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue1EvenOdd {
    public static int evenodd(int n){
        if(n%2 == 0){
            System.out.println("The given number is even.");
        } else {
            System.out.println("The given number is odd.");
        }
        return n;
    }
    public static void main(String[] args) {
        // Q1. Write a Java function that takes an integer as input and prints "Even" if the number is even and "Odd" if it's odd.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check whether it is even or odd: ");
        int n = sc.nextInt();
        int check = evenodd(n);

    }
}
