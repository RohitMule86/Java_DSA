package Ch3Loops;
import java.util.Scanner;
public class displayAPOddMehod2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int a = 4;
        //For +ve terms only
        for(int i=1; i<=n; i++)
        {
            System.out.print(a + " ");
            a += 3;
        }
        //Write code for -ve terms also
    }
}
