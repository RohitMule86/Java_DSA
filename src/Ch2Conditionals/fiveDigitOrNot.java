package Ch2Conditionals;

import java.util.Scanner;

public class fiveDigitOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter five digit number: ");
        int n = sc.nextInt();
        if(n>= 10000& n<=99999)
        {
            System.out.println("The number you've entered is of the five digits.");
        }
        else
        {
            System.out.println("The number you've entered is not a five digit number.");
        }
    }
}
