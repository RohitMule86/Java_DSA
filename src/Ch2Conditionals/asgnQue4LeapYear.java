package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue4LeapYear {
    public static void leapyear(int n){
        if(n%4==0){
            System.out.println("The year is a leap year.");
        } else {
            System.out.println("The year is not a leap year.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Implement a Java function to determine if a given year is a leap year or not. Print "Leap Year" if true, otherwise print "Not a Leap Year."
        System.out.print("Enter year to check whether it is leap or not: ");
        int n = sc.nextInt();
        leapyear(n);
    }
}
