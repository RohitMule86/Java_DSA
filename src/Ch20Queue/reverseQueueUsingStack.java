package Ch20Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class reverseQueueUsingStack {

    static Queue<Integer> queue;

    static void print(){
        System.out.println(queue);
    }

    static void reversequeue(){
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()){
            stack.push(queue.remove());
        }
        while (!stack.isEmpty()){
            queue.add(stack.pop());
        }
    }


    public static void main(String[] args) {
        queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);
        queue.add(60);
        queue.add(70);
        queue.add(80);
        queue.add(90);
        queue.add(100);
        System.out.print("The queue is ");
        print();
        reversequeue();
        System.out.print("The reversed queue is ");
        print();
    }
}
