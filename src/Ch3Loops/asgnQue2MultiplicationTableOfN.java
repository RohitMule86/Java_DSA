package Ch3Loops;

import java.util.Scanner;

public class asgnQue2MultiplicationTableOfN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Q.2. Write a Java program to print a multiplication table for a given number 'n'.
        int pro = 1;
        System.out.print("Enter a number to print the multiplication table: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(+n+" * " +i+ " = " +n*i+ " ");
        }
    }
}
