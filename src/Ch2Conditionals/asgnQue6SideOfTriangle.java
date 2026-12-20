package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue6SideOfTriangle {
    public static void main(String[] args) {
        //Q.6. Create a Java function that takes three integer parameters representing the sides of a triangle and prints whether it's equilateral, isosceles, or scalene.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter details of triangle to check: ");
        System.out.print("Enter height of triangle: ");
        float height = sc.nextFloat();
        System.out.print("Enter base of triangle: ");
        float base = sc.nextFloat();
        System.out.print("Enter hypotenuse of triangle: ");
        float hypotenuse = sc.nextFloat();

        if (height == base && base == hypotenuse){
            System.out.println("It is a equilateral triangle.");
        } else if (height == base || height == hypotenuse) {
            System.out.println("It is a isoscales triangle.");
        } else {
            System.out.println("It is a scalane triangle.");
        }
    }
}
