package Ch9Strings;

import java.util.Scanner;

public class convertIntToString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        //String s = "" + n; //Convert number to string
        String s = Long.toString(n); //Big data type
        //String s = Integer.toString(n);
        System.out.println(s);
        System.out.println(s.length()); //Total number of digits in a string without using loops

    }
}
