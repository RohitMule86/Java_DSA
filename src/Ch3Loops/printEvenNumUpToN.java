package Ch3Loops;
import java.util.Scanner;
public class printEvenNumUpToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("The even numbers from 1 to %d is as follows: ");
        for(int i=0; i<=n; i++)
        {
            if(n%2==0)
            {
                System.out.print(n);
            }
            //erro occured correct it
        }
    }
}
