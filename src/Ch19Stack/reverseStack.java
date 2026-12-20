package Ch19Stack;

import java.util.Stack;

public class reverseStack {
    public static void main(String[] args) {
        Stack<Integer> stOriginal = new Stack<>();
        stOriginal.push(10);
        stOriginal.push(20);
        stOriginal.push(30);
        stOriginal.push(40);
        System.out.println("Original stack: "+stOriginal);

        Stack<Integer> stReverse = new Stack<>();
        while (!stOriginal.isEmpty()){
            //Different way
//            int element = stOriginal.pop();
//            stReverse.push(element);

            //Easy way
            stReverse.push(stOriginal.pop());
        }
        System.out.println("After removing all the elements from the original stack: "+stOriginal);
        System.out.println("Reversed stack: "+stReverse);
    }
}
