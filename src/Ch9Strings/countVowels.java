package Ch9Strings;

import java.util.Scanner;

public class countVowels {
    public static boolean isVowel(char ch){
        if (ch =='a' ) return  true;
        if (ch =='e') return  true;
        if (ch =='i') return  true;
        if (ch =='o') return  true;
        if (ch =='u') return  true;
        if (ch =='A' ) return  true;
        if (ch =='E') return  true;
        if (ch =='I') return  true;
        if (ch =='O') return  true;
        if (ch =='U') return  true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int n = s.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(isVowel(ch) == true) count++;
        }
        System.out.println(count);
    }
}
