package Ch13Recursion;

import java.util.Scanner;

public class factorial {

    public static int fact(int n){
        if (n==1 || n==0) return 1; //Base case (n==1)
        return n*fact(n-1); //Recursive Call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("The factorial of "+n+" is "+fact(n)+".");
    }
}
