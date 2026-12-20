package Ch1BasicsOfJava.WhileLoop;

import java.util.Scanner;

public class basicsOfWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int i = 1;
        while (i<=n) { //Prints from 1 upto N
            System.out.print(i+" ");
            i++;
        }
    }
}
