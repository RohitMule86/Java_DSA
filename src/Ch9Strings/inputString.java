package Ch9Strings;

import java.util.Scanner;

public class inputString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        //String str = sc.next(); //To store single word
        String str2 = sc.nextLine(); //To store full sentence
        System.out.print("Hi ");
        System.out.println(str2);
    }
}
