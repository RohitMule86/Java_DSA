package Ch9Strings;

import java.util.Scanner;

public class containsAndstartsWith {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String c = "Physics Wallah Skills";
        //contains() and startsWith() gives ans in boolean
        System.out.println(c.contains("Wallah Skills")); //Substring or continuous part of string. It will be true if it is continuous
        System.out.println(c.startsWith("Phy"));
        System.out.println(c.endsWith("lls"));
        System.out.println(c.charAt(4));
        System.out.println(c.length());
    }
}
