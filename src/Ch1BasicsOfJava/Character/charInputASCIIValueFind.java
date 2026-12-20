package Ch1BasicsOfJava.Character;

import java.util.Scanner;

public class charInputASCIIValueFind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        System.out.print("The value of input char is ");
        System.out.println((int)ch); //Printing ASCII value of input char by using type casting
    }
}
