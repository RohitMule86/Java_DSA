package Ch3Loops;
import java.util.Scanner;
public class print1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number up to which you want to print the numbers: ");
        int n = sc.nextInt();
        System.out.println("The numbers from 1 to N is as follows: ");
        for(int i=1; i<=n; i++) {
            System.out.print(i + "  ");
        }
    }
}
