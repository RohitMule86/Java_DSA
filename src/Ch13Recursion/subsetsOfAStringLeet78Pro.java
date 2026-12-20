package Ch13Recursion;

import java.util.ArrayList;

public class subsetsOfAStringLeet78Pro {

    //Note: Array list of integers is called an array.
    //Note: Array list of array is called a list or an array list.

    //We can also store it into an array list
    static ArrayList<String> arr = new ArrayList<>(); //Make it global

    public static void printSubsets(int i, String s, String ans){
        if (i==s.length()){
            //System.out.print(ans);
            arr.add(ans); //Add ans into the ArrayList
            return;
        }
        char ch = s.charAt(i);
        printSubsets(i+1,s,ans+ch); //take
        printSubsets(i+1,s,ans); //not take

    }

    public static void main(String[] args) {
        String s = "abcd";
        arr = new ArrayList<>(); //reset before calling method because if we're on leetcode it will keep prev ans and add new into it leading to throw the error
        printSubsets(0,s," ");
        System.out.println(arr); //Lastly print array list
    }
}
