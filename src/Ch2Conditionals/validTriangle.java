package Ch2Conditionals;
import java.util.Scanner;
public class validTriangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size first side: ");
        int a = sc.nextInt();
        System.out.print("Enter the size second side: ");
        int b = sc.nextInt();
        System.out.print("Enter the size third side: ");
        int c = sc.nextInt();
        if((a+b)>c && (b+c)>a && (c+a)>b) System.out.println("It's a valid triangle.");
        else System.out.println("It's not a valid triangle.");
    }
}
