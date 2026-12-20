package Ch13Recursion;

import java.util.Scanner;

public class printNTo1 {

    public static void nto1(int n){
        //Prints: N to 1
        if (n==0) return; //base case
        System.out.print(n+" "); //work
        nto1(n-1); //recursive call


        //Prints: 1 to N
//        if (n==0) return; //base case
//        nto1(n-1); //recursive call
//        System.out.print(n+" "); //work
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n to print n to 1: ");
        int n = sc.nextInt();
        nto1(n);
    }
}
