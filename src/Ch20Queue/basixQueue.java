package Ch20Queue;

import java.util.LinkedList;
import java.util.Queue;

public class basixQueue {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        //Add operations
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        System.out.println(que);
        que.remove();
        System.out.println(que);
        que.poll(); //used to remove
        System.out.println(que);
        System.out.println(que.peek());
        System.out.println(que.size());
        System.out.println(que.isEmpty());
    }
}
