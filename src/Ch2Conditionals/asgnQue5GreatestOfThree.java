package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue5GreatestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Q.5. Write a Java program to find and print the greatest of three numbers entered by the user.
        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();
        System.out.print("Enter third number: ");
        int n3 = sc.nextInt();
//        if (n1 > n2 && n1 > n3) {
//            System.out.printf("The first number %d is greatest.\n", n1);
//        } else if (n2 > n1 && n2 > n3) {
//            System.out.printf("The second number %d is greatest.\n", n2);
//        } else {
//            System.out.printf("The third number %d is greatest.\n", n3);
//        }
        if (n1 > n2 && n1 > n3) {
            System.out.println(+ n1 + " is greatest.");
        } else if (n2 > n1 && n2 > n3) {
            System.out.println(+ n2 + " is greatest.");
        } else {
            System.out.println(+ n3 + " is greatest.");
        }
        sc.close(); // Always close the Scanner to avoid resource leaks
    }
}
