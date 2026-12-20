package Ch2Conditionals;
import java.util.Scanner;
public class ternaryOperatorEvenOrOdd
{
    public static void main(String[] args)
    {
        //Num is even or odd by ternary operator
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println((n%2 == 0)?"It's a even number.":"It's a odd number.");
    }
}
