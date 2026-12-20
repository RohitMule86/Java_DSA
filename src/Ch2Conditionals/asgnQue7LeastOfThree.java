package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue7LeastOfThree {
    public static void main(String[] args) {
        //Q.7. Develop a Java program to find and print the least of three numbers using nested if-else statements.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();
        System.out.print("Enter third number: ");
        int n3 = sc.nextInt();

        if (n1 < n2 && n1 < n3) {
            System.out.println(+ n1 + " is smallest.");
        } else if (n2 < n1 && n2 < n3) {
            System.out.println(+ n2 + " is smallest.");
        } else {
            System.out.println(+ n3 + " is smallest.");
        }
        sc.close();
    }
}
