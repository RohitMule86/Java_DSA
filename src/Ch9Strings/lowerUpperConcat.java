package Ch9Strings;

import java.util.Scanner;

public class lowerUpperConcat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Raghva Garg is 24 years old";
        String lower = s.toLowerCase();
        String upper = s.toUpperCase();

        //System.out.println(s.toLowerCase());
        System.out.println(lower);
        System.out.println(upper);

        String a = "abc";
        String b ="xyz";
        String concat = a.concat(b); //Nothing
        System.out.println(concat);
        System.out.println(a.concat(b));
        a = a.concat(b);
        System.out.println(a);
        String empty = "";
        System.out.println(empty.length());
    }
}
