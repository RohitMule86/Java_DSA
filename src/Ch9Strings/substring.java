package Ch9Strings;

import java.util.Scanner;

public class substring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "abcde";
        System.out.println(s.substring(1)); //Prints 3 and onwards i.e.bcd
        System.out.println(s.substring(3));
        System.out.println(s.substring(4));
        System.out.println(s.substring(1,4)); //ans - bcd; here (i, j) it will print last index by j-1.
        //System.out.println(s.substring(2,3)); // from 2 to 2 will be printed
        System.out.println(s.substring(0,5));
    }
}
