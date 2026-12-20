package Ch9Strings;

import java.util.Scanner;

public class printAllSubstrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Print all the substrings of a given string
        String s = "abcde";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i+1; j <= s.length(); j++) {
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}
