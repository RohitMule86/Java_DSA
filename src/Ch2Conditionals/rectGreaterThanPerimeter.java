package Ch2Conditionals;
import java.util.Scanner;
public class rectGreaterThanPerimeter
{
    public static void main(String[] args)
    {
        //Q. Check whether the area of rect is great that peri
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        int l = sc.nextInt();
        System.out.print("Enter breadth: ");
        int b = sc.nextInt();
        int area = l*b;
        int perimeter = 2*(l+b);
        System.out.println("The area of the rectangle is " +area);
        System.out.println("The area of the rectangle is " +perimeter);
        if(area>perimeter)
        {
            System.out.println("The area of the rectangle is greater than its perimeter.");
        }
        else
        {
            System.out.println("The area of the rectangle is not greater than its perimeter.");
        }
    }
}
