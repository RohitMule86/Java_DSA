package Ch2Conditionals;

import java.util.Scanner;

public class absoulteValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        if (n < 0){
            System.out.println("The absolute value of "+n+" is "+n*(-1)+".");
        }
        else {
            System.out.println("The absolute value of "+n+" is "+n+".");
        }
    }
}
