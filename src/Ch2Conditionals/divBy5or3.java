package Ch2Conditionals;
import java.util.Scanner;
public class divBy5or3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether it is divisible by 5 or 3: ");
        int n = sc.nextInt();
        if(n%3 == 0 || n%5 == 0)
        {
            System.out.println("The number is divisible by 5 OR 3.");
        }
        else
        {
            System.out.println("The number is not divisible by 5 OR 3.");
        }
    }
}
