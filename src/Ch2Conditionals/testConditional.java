package Ch2Conditionals;

import java.util.Scanner;

public class testConditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();
        switch (grade){
            case "A":
                System.out.println("Excellent");
                break;
            case "B":
                System.out.println("Good");
                break;
            case "C":
                System.out.println("Fair");
                break;
            default:
                System.out.println("Invalid Grade!");
                break;
        }
    }
}
