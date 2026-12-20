package Ch13Recursion;

import java.util.Scanner;

public class printIncreasingAfterCall {

    public static void nto1(int n){
        if (n==0) return; //base
        nto1(n-1); //call
        System.out.print(n+" "); //work
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        nto1(n);
    }

}
