package Ch7ArrayList;

import java.util.ArrayList;

public class arrayListString {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        al.add("Geeks");
        al.add("Geeks");
        System.out.println("Original list: "+al);
        al.add(1,"For");
        System.out.println("After adding element at index 1: "+al);
        al.remove("Geeks");
        System.out.println("Element Geeks removed: "+al);
        al.set(0,"GFG");
        System.out.println("List after updation of value: "+al);
    }
}
