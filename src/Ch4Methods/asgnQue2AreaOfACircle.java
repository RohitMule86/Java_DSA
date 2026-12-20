package Ch4Methods;

import java.util.Scanner;

public class asgnQue2AreaOfACircle {

    //Method to calculate area of a circle
    public static float areaOfCircle(float r){
        float PI = 3.1415f;
        return PI*r*r;
    }

    public static void main(String[] args) {
        //Q.2. Write a method that takes the radius of a circle as an argument and returns its area.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of a circle to calculate its area: ");
        float r = sc.nextFloat();
        float result = areaOfCircle(r);
        System.out.print("The area of the circle is "+result);
        sc.close(); // Close the scanner
    }
}
