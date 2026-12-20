package Ch13Recursion;

import java.util.Scanner;

public class nthFibonacciNumberLeet509Pro {
    //Leetcode 509
    public static int nthfibonacci(int n){
        if (n<=1) return n; //Or the condition can be (n==0 || n==1) (NOT CONFIDENT)
        return nthfibonacci(n-1) + nthfibonacci(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println(nthfibonacci(n));
    }
}
